package cl.uchile.dcc.controller.state

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.GameUnit
import cl.uchile.dcc.model.exceptions.{InvalidActionException, InvalidMovementException, InvalidTargetException, RequirementNotMetException}

/**
 * Active game state where turns advance and units can execute actions normally.
 */
class PlayingState extends GameState:
  /** @return False because the match is still in progress. */
  override def isGameOver: Boolean = false

  /** @return A message indicating that the game is in progress. */
  override def statusMessage: String = "Game in progress."

  /**
   * Advances action bars through the controller until a unit is ready to act.
   *
   * @param controller The controller managing the turn scheduler.
   * @return Some(unit) for the next ready unit, or None if no units are registered.
   */
  override def decideNextTurn(controller: GameController): Option[GameUnit] =
    controller.advanceToNextTurn()

  /**
   * Executes an action for the currently active unit.
   * If an observer transitions the controller to GameOverState during execution,
   * returns the game-over message instead of the standard execution message.
   *
   * @param controller The controller managing turns and state.
   * @param action     The action to execute.
   * @param target     The target of the action.
   * @return A message indicating the outcome of the action or game over.
   */
  override def executeAction(controller: GameController, action: Action, target: Target): String =
    controller.getCurrentUnit.map { sourceUnit =>
      try
        sourceUnit.executeAction(action, target)
        controller.completeTurnFor(sourceUnit)
        val message = controller.resolvePostActionMessage(s"${sourceUnit.name} executed ${action.name}.")
        println(message)
        message
      catch
        case e: RequirementNotMetException =>
          val message = s"Action failed: ${e.getMessage}"
          println(message)
          message
        case e: InvalidMovementException =>
          val message = s"Invalid movement: ${e.getMessage}"
          println(message)
          message
        case e: InvalidTargetException =>
          val message = s"Invalid target: ${e.getMessage}"
          println(message)
          message
        case e: InvalidActionException =>
          val message = s"Invalid action: ${e.getMessage}"
          println(message)
          message
    }.getOrElse("No unit is ready to act.")

  /**
   * Returns the standard action message because the match is still active.
   *
   * @param actionMessage The standard message for the completed action.
   * @return The same action message.
   */
  override def onActionCompleted(actionMessage: String): String = actionMessage