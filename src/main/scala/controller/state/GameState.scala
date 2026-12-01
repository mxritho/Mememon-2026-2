package cl.uchile.dcc.controller.state

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.GameUnit

trait GameState:
  def isGameOver: Boolean

  def statusMessage: String

  def decideNextTurn(controller: GameController): Option[GameUnit]

  def executeAction(controller: GameController, action: Action, target: Target): String

  def onActionCompleted(actionMessage: String): String