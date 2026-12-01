package cl.uchile.dcc.controller.state

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.{GameUnit, Player}

class GameOverState(val defeatedTeam: Player) extends GameState:
  override def isGameOver: Boolean = true

  override def statusMessage: String = s"Game Over! ${defeatedTeam.name} has been defeated."

  override def decideNextTurn(controller: GameController): Option[GameUnit] = None

  override def executeAction(controller: GameController, action: Action, target: Target): String =
    println(statusMessage)
    statusMessage

  override def onActionCompleted(actionMessage: String): String = statusMessage