package cl.uchile.dcc.controller

import cl.uchile.dcc.controller.state.{GameOverState, GameState, PlayingState}
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.{GameUnit, Player}
import cl.uchile.dcc.model.exceptions.InvalidActionException
import cl.uchile.dcc.model.factories.entities.*
import cl.uchile.dcc.model.map.{BoardPanel, Panel}
import cl.uchile.dcc.model.observer.{Observer, Subject}
import cl.uchile.dcc.turnscheduler.TurnScheduler

import scala.util.Random

/**
 * Controller responsible for managing the flow of the game, including teams, board setup,
 * turns, actions, random match initialization via factories, and game-over notifications.
 */
class GameController extends Observer[Player]:
  private val turnScheduler = new TurnScheduler()
  private var state: GameState = new PlayingState()
  private var _players: List[Player] = List()
  private var _board: List[Panel] = List()

  /** @return The list of players registered in the current game. */
  def players: List[Player] = _players

  /** @return The list of panels composing the game board. */
  def board: List[Panel] = _board

  /** @return True if the match has ended due to a team defeat, false otherwise. */
  def isGameOver: Boolean = state.isGameOver

  /** @return A human-readable description of the current game status. */
  def statusMessage: String = state.statusMessage

  /**
   * Registers a player team in the game, subscribes this controller as an observer of team defeat,
   * and registers all units of the team in the turn scheduler.
   *
   * @param player The player team to register.
   */
  def registerPlayer(player: Player): Unit =
    if (!_players.contains(player))
      _players = _players :+ player
      player.attach(this)
      player.units.foreach(addUnitToGame)

  /**
   * Adds a unit to the game and registers it in the turn scheduler.
   *
   * @param unit The unit to add.
   */
  def addUnitToGame(unit: GameUnit): Unit =
    turnScheduler.addUnit(unit)

  /**
   * Removes a unit from the game and the turn scheduler.
   *
   * @param unit The unit to remove.
   */
  def removeUnitFromGame(unit: GameUnit): Unit =
    turnScheduler.removeUnit(unit)

  /**
   * Retrieves the unit whose turn is currently active.
   *
   * @return Some(unit) if a unit is ready to act, or None otherwise.
   */
  def getCurrentUnit: Option[GameUnit] =
    turnScheduler.getTurn()

  /**
   * Advances action bars until a unit is ready to take its turn, respecting the current game state.
   *
   * @return Some(unit) for the next unit to act, or None if the game is over or no units are registered.
   */
  def decideNextTurn(): Option[GameUnit] =
    state.decideNextTurn(this)

  /**
   * Internal turn advancement delegated by [[PlayingState]].
   *
   * @return Some(unit) for the next unit to act, or None if no units are registered.
   */
  private[controller] def advanceToNextTurn(): Option[GameUnit] =
    if (turnScheduler.calculateMaxActionBar().isEmpty)
      None
    else
      while (getCurrentUnit.isEmpty)
        turnScheduler.increaseAllActionBars(1.0)
      getCurrentUnit

  /**
   * Gets the list of available actions for a specific unit.
   *
   * @param unit The unit to query.
   * @return The list of available actions for that unit.
   */
  def getAvailableActions(unit: GameUnit): List[Action] =
    unit.availableActions

  /**
   * Executes an action from the current unit against a target according to the current game state.
   * If a team is defeated during execution, the game-over message is delivered instead of the action message.
   *
   * @param action The action to execute.
   * @param target The target of the action.
   * @return A message describing either the executed action, an error, or game termination.
   */
  def executeAction(action: Action, target: Target): String =
    state.executeAction(this, action, target)

  /**
   * Ends the active unit's turn by resetting its action bar and removing defeated units from combat.
   *
   * @param sourceUnit The unit that just completed its action.
   */
  private[controller] def completeTurnFor(sourceUnit: GameUnit): Unit =
    turnScheduler.resetActionBar(sourceUnit)
    turnScheduler.calculateMaxActionBar().keys.filter(_.hp <= 0).foreach(removeUnitFromGame)

  /**
   * Resolves the post-action message through the current game state.
   *
   * @param actionMessage The default message for the executed action.
   * @return The final message to deliver (action message or game-over message).
   */
  private[controller] def resolvePostActionMessage(actionMessage: String): String =
    state.onActionCompleted(actionMessage)

  /**
   * Receives immediate notification when a registered player team is completely defeated
   * and transitions the controller into [[GameOverState]].
   *
   * @param subject      The defeated player subject.
   * @param defeatedTeam The defeated [[Player]] team.
   */
  override def update(subject: Subject[Player], defeatedTeam: Player): Unit =
    state = new GameOverState(defeatedTeam)

  /**
   * Initializes a new randomized match using default character factories for Player 1
   * and an enemy factory for Player 2.
   *
   * @param teamSize   Number of units generated per team.
   * @param gridWidth  Width of the board grid in panels.
   * @param gridHeight Height of the board grid in panels.
   * @param random     Random number generator used for unit, resource, and placement selection.
   */
  def initializeGame(teamSize: Int = 3, gridWidth: Int = 3, gridHeight: Int = 3, random: Random = new Random()): Unit =
    val teamOneFactories: List[UnitFactory] = List(
      new KnightFactory(random),
      new ArcherFactory(random),
      new ThiefFactory(random),
      new BlackMageFactory(random),
      new WhiteMageFactory(random))
    val teamTwoFactories: List[UnitFactory] = List(new EnemyFactory(random))
    initializeGameWithFactories(teamOneFactories, teamTwoFactories, teamSize, gridWidth, gridHeight, random)

  /**
   * Initializes a new randomized match using the provided unit factories for each team,
   * creating the board grid, generating randomized units with their resources, placing them
   * on panels, and registering both teams in the controller and turn scheduler.
   *
   * @param teamOneFactories Factories used to generate Player 1's units.
   * @param teamTwoFactories Factories used to generate Player 2's units.
   * @param teamSize         Number of units generated per team.
   * @param gridWidth        Width of the board grid in panels.
   * @param gridHeight       Height of the board grid in panels.
   * @param random           Random number generator used for factory and placement selection.
   */
  def initializeGameWithFactories(teamOneFactories: List[UnitFactory], teamTwoFactories: List[UnitFactory], teamSize: Int = 3, gridWidth: Int = 3,
                                  gridHeight: Int = 3, random: Random = new Random()): Unit =
    if (teamOneFactories.isEmpty || teamTwoFactories.isEmpty || teamSize <= 0 || gridWidth <= 0 || gridHeight <= 0)
      throw new InvalidActionException("Game initialization requires positive dimensions, team size, and non-empty factories")

    clearCurrentGame()
    _board = createBoard(gridWidth, gridHeight)

    val teamOneUnits = List.fill(teamSize) {
      val factory = teamOneFactories(random.nextInt(teamOneFactories.length))
      factory.make()
    }
    val teamTwoUnits = List.fill(teamSize) {
      val factory = teamTwoFactories(random.nextInt(teamTwoFactories.length))
      factory.make()
    }

    teamOneUnits.foreach(unit => _board(random.nextInt(_board.length)).addUnit(unit))
    teamTwoUnits.foreach(unit => _board(random.nextInt(_board.length)).addUnit(unit))

    registerPlayer(new Player(teamOneUnits, "Player 1"))
    registerPlayer(new Player(teamTwoUnits, "Player 2"))

  /**
   * Builds a rectangular grid of [[BoardPanel]]s and links orthogonally adjacent neighbors.
   *
   * @param width  Number of columns.
   * @param height Number of rows.
   * @return The flat list of linked [[Panel]] instances.
   */
  private def createBoard(width: Int, height: Int): List[Panel] =
    val panelMap: Map[(Int, Int), Panel] =
      (for x <- 0 until width
           y <- 0 until height
      yield (x, y) -> (new BoardPanel(x, y): Panel)).toMap

    for
      ((x, y), panel) <- panelMap
      (nx, ny) <- List((x + 1, y), (x - 1, y), (x, y + 1), (x, y - 1))
      neighbor <- panelMap.get((nx, ny))
    do panel.addAdjacentPanel(neighbor)
    panelMap.values.toList

  /**
   * Clears previous players, board panels, turn scheduler entries, and resets state to active play.
   */
  private def clearCurrentGame(): Unit =
    _players.foreach(_.detach(this))
    _players = List()
    _board = List()
    turnScheduler.calculateMaxActionBar().keys.foreach(removeUnitFromGame)
    state = new PlayingState()

  /**
   * Resets the game state by setting all registered units' action bars back to zero
   * and restoring the active playing state.
   */
  def resetGameState(): Unit =
    turnScheduler.calculateMaxActionBar().keys.foreach(unit => turnScheduler.resetActionBar(unit))
    state = new PlayingState()