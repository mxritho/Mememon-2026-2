package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.map.Panel

/** Contract defining an entity capable of executing actions in the game. */
trait Source:
  val name: String
  def availableActions: List[Action]
  def findAction(actionName: String): Option[Action]
  def executeAction(action: Action, target: Target): Unit
  def applyAttackTo(target: Target): Unit
  def checkAttackRequirements(): Unit
  def checkMagicRequirements(manaCost: Int): Unit
  def executeMove(targetPanel: Panel, currentPanel: Panel): Unit