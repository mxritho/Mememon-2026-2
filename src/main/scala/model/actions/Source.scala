package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.items.*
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

  def equipSword(sword: Sword): Unit

  def equipDagger(dagger: Dagger): Unit

  def equipBow(bow: Bow): Unit

  def equipWand(wand: Wand): Unit

  def equipStaff(staff: Staff): Unit

  def consumeHealingPotion(potion: HealingPotion): Unit

  def consumeStrengthPotion(potion: StrengthPotion): Unit

  def consumeManaPotion(potion: ManaPotion): Unit

  def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Unit