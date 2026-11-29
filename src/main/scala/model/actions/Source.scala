package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.items.*
import cl.uchile.dcc.model.map.Panel

/**
 * Contract defining an entity capable of executing actions in the game.
 */
trait Source:
  /** The name of the source. */
  val name: String

  /** @return The list of actions available to this source. */
  def availableActions: List[Action]

  /**
   * Finds an available action by its name.
   *
   * @param actionName The name of the action to look up.
   * @return Some(action) if found, or None otherwise.
   */
  def findAction(actionName: String): Option[Action]

  /**
   * Executes an action against the specified target.
   *
   * @param action The action to perform.
   * @param target The target of the action.
   */
  def executeAction(action: Action, target: Target): Unit

  /**
   * Applies this source's physical attack damage to the given target.
   *
   * @param target The target receiving physical attack damage.
   */
  def applyAttackTo(target: Target): Unit

  /**
   * Checks whether this source meets the requirements to perform a physical attack.
   */
  def checkAttackRequirements(): Unit

  /**
   * Moves this source from its current panel to the target panel.
   *
   * @param targetPanel  The destination panel.
   * @param currentPanel The origin panel.
   */
  def executeMove(targetPanel: Panel, currentPanel: Panel): Unit

  /**
   * Attempts to equip a sword on this source.
   *
   * @param sword The sword to equip.
   */
  def equipSword(sword: Sword): Unit

  /**
   * Attempts to equip a dagger on this source.
   *
   * @param dagger The dagger to equip.
   */
  def equipDagger(dagger: Dagger): Unit

  /**
   * Attempts to equip a bow on this source.
   *
   * @param bow The bow to equip.
   */
  def equipBow(bow: Bow): Unit

  /**
   * Attempts to equip a wand on this source.
   *
   * @param wand The wand to equip.
   */
  def equipWand(wand: Wand): Unit

  /**
   * Attempts to equip a staff on this source.
   *
   * @param staff The staff to equip.
   */
  def equipStaff(staff: Staff): Unit

  /**
   * Attempts to consume a healing potion from this source's inventory.
   *
   * @param potion The healing potion to consume.
   */
  def consumeHealingPotion(potion: HealingPotion): Unit

  /**
   * Attempts to consume a strength potion from this source's inventory.
   *
   * @param potion The strength potion to consume.
   */
  def consumeStrengthPotion(potion: StrengthPotion): Unit

  /**
   * Attempts to consume a mana potion from this source's inventory.
   *
   * @param potion The mana potion to consume.
   */
  def consumeManaPotion(potion: ManaPotion): Unit

  /**
   * Attempts to consume a magic strength potion from this source's inventory.
   *
   * @param potion The magic strength potion to consume.
   */
  def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Unit

  /**
   * Attempts to cast the dark magic spell Thunder on a target.
   *
   * @param action The Thunder spell action.
   * @param target The target unit.
   */
  def castThunder(action: Thunder, target: Target): Unit

  /**
   * Attempts to cast the dark magic spell Meteor on a target panel.
   *
   * @param action The Meteor spell action.
   * @param target The target panel.
   */
  def castMeteor(action: Meteor, target: Target): Unit

  /**
   * Attempts to cast the light magic spell Healing on a target character.
   *
   * @param action The Healing spell action.
   * @param target The target character.
   */
  def castHealing(action: HealingSpell, target: Target): Unit

  /**
   * Attempts to cast the light magic spell Purification on a target enemy.
   *
   * @param action The Purification spell action.
   * @param target The target enemy.
   */
  def castPurification(action: Purification, target: Target): Unit
