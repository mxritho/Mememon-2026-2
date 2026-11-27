package cl.uchile.dcc.controller

import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.GameUnit
import cl.uchile.dcc.model.exceptions.{InvalidActionException, InvalidMovementException, InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.turnscheduler.TurnScheduler

/**
 * Controller responsible for managing the flow of the game, including units, turns, and actions.
 */
class GameController:
  private val turnScheduler = new TurnScheduler()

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
   * If the action succeeds, the current unit's action bar is reset to end its turn.
   * If a game rule exception is thrown, the turn does not change.
   *
   * @param action The action to execute.
   * @param target The target of the action.
   */
  def executeAction(action: Action, target: Target): Unit =
    getCurrentUnit.foreach { sourceUnit =>
      try
        sourceUnit.executeAction(action, target)
        turnScheduler.resetActionBar(sourceUnit)
      catch
        case e: RequirementNotMetException =>
          println(s"Action failed: ${e.getMessage}")
        case e: InvalidMovementException =>
          println(s"Invalid movement: ${e.getMessage}")
        case e: InvalidTargetException =>
          println(s"Invalid target: ${e.getMessage}")
        case e: InvalidActionException =>
          println(s"Invalid action: ${e.getMessage}")
    }

  /**
   * Resets the game state by setting all registered units' action bars back to zero.
   */
  def resetGameState(): Unit =
    turnScheduler.calculateMaxActionBar().keys.foreach(unit => turnScheduler.resetActionBar(unit))
