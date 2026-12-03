package cl.uchile.dcc.controller.state

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.GameUnit

/**
 * Contract representing the lifecycle state of a [[GameController]].
 */
trait GameState:
  /** @return True if the game has ended, false while play is active (for querying/testing). */
  def isGameOver: Boolean

  /** @return A human-readable description of the current game state. */
  def statusMessage: String

  /**
   * Decides the next unit to act according to the current game state.
   *
   * @param controller The controller delegating turn resolution.
   * @return Some(unit) if the game is active and a unit can act, or None otherwise.
   */
  def decideNextTurn(controller: GameController): Option[GameUnit]

  /**
   * Handles action execution according to the current game state.
   *
   * @param controller The controller delegating action execution.
   * @param action     The action to execute.
   * @param target     The target of the action.
   * @return A message describing either the executed action or the game-over state.
   */
  def executeAction(controller: GameController, action: Action, target: Target): String

  /**
   * Produces the final response message right after an action finishes executing.
   *
   * @param actionMessage The standard message for the completed action.
   * @return Either the standard action message or the game-over message if the game just ended.
   */
  def onActionCompleted(actionMessage: String): String