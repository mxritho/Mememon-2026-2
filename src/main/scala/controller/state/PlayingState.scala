package cl.uchile.dcc.controller.state

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.GameUnit
import cl.uchile.dcc.model.exceptions.{InvalidActionException, InvalidMovementException, InvalidTargetException, RequirementNotMetException}

class PlayingState extends GameState:
  override def isGameOver: Boolean = false

  override def statusMessage: String = "Game in progress."

  override def decideNextTurn(controller: GameController): Option[GameUnit] =
    controller.advanceToNextTurn()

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

  override def onActionCompleted(actionMessage: String): String = actionMessage