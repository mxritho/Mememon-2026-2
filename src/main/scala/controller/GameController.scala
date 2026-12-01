package cl.uchile.dcc.controller

import cl.uchile.dcc.controller.state.{GameOverState, GameState, PlayingState}
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.{GameUnit, Player}
import cl.uchile.dcc.model.observer.{Observer, Subject}
import cl.uchile.dcc.turnscheduler.TurnScheduler

/**
 * Controller responsible for managing the flow of the game, including units and turns.
 */
class GameController extends Observer[Player]:
  private val turnScheduler = new TurnScheduler()
  private var state: GameState = new PlayingState()
  private var _players: List[Player] = List()

  def players: List[Player] = _players

  def isGameOver: Boolean = state.isGameOver

  def statusMessage: String = state.statusMessage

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
   * Advances action bars until a unit is ready to take its turn.
   *
   * @return Some(unit) for the next unit to act, or None if no units are registered.
   */
  def decideNextTurn(): Option[GameUnit] =
    state.decideNextTurn(this)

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
   * Executes an action from the current unit against a target.
   *
   * @param action The action to execute.
   * @param target The target of the action.
   * @return A message describing the result of the action.
   */
  def executeAction(action: Action, target: Target): String =
    state.executeAction(this, action, target)

  private[controller] def completeTurnFor(sourceUnit: GameUnit): Unit =
    turnScheduler.resetActionBar(sourceUnit)
    turnScheduler.calculateMaxActionBar().keys.filter(_.hp <= 0).foreach(removeUnitFromGame)

  private[controller] def resolvePostActionMessage(actionMessage: String): String =
    state.onActionCompleted(actionMessage)

  override def update(subject: Subject[Player], defeatedTeam: Player): Unit =
    state = new GameOverState(defeatedTeam)

  /**
   * Resets the game state by setting all registered units' action bars back to zero.
   */
  def resetGameState(): Unit =
    turnScheduler.calculateMaxActionBar().keys.foreach(unit => turnScheduler.resetActionBar(unit))
    state = new PlayingState()