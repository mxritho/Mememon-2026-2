package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.*
import cl.uchile.dcc.model.map.Panel
import cl.uchile.dcc.model.observer.BaseSubject

/**
 * Base abstract class for all combat units, providing shared combat, movement,
 * defeat notification, and validation logic.
 *
 * @param name   The name of the unit.
 * @param _hp    The initial health points of the unit.
 * @param weight The base weight of the unit.
 */
abstract class AbstractUnit(override val name: String, private var _hp: Int, override val weight: Int)
  extends BaseSubject[GameUnit] with GameUnit:

  /** The maximum health points of this unit. */
  override val maxHp: Int = math.max(0, _hp)

  /** @return The current health points of this unit. */
  override def hp: Int = _hp

  /**
   * Modifies the unit's current HP within the valid range [0, maxHp].
   *
   * @param delta The amount to add (positive) or subtract (negative) from current HP.
   */
  protected def modifyHp(delta: Int): Unit =
    val wasAlive = _hp > 0
    _hp = math.max(0, math.min(maxHp, _hp + delta))
    if (wasAlive && _hp == 0)
      notifyObservers(this)

  /** @return The physical attack damage of this unit. */
  def getAttackDamage: Int

  /** @return The default list of actions available to this unit. */
  override def availableActions: List[Action] = List(new Attack())

  /**
   * Searches for an available action matching the given name.
   *
   * @param actionName The name of the action to find.
   * @return Some(action) if present, or None otherwise.
   */
  override def findAction(actionName: String): Option[Action] =
    availableActions.find(_.name == actionName)

  /**
   * Delegates the incoming action back to the action using double dispatch.
   *
   * @param action The action received by this unit.
   * @param source The unit executing the action.
   */
  override def receiveAction(action: Action, source: Source): Unit =
    action.doAction(source, this)

  /**
   * Applies physical damage reduced by this unit's defense.
   *
   * @param damage The raw physical attack damage.
   */
  override def receiveDamage(damage: Int): Unit =
    val actualDamage = math.max(0, damage - defense)
    modifyHp(-actualDamage)

  /**
   * Applies direct magic damage without defense mitigation.
   *
   * @param damage The magic damage points to subtract.
   */
  override def receiveMagicDamage(damage: Int): Unit =
    modifyHp(-math.max(0, damage))

  /**
   * Executes an action against a target if this unit is alive.
   *
   * @param action The action to perform.
   * @param target The target receiving the action.
   */
  override def executeAction(action: Action, target: Target): Unit =
    if (this.hp <= 0)
      throw new RequirementNotMetException(s"The unit $name is defeated and cannot perform actions")
    action.doAction(this, target)

  /**
   * Receives a physical attack if this unit is still alive.
   *
   * @param action The attack action.
   * @param source The attacking unit.
   */
  override def receiveAttack(action: Attack, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"The unit $name is already defeated and cannot be attacked")
    source.applyAttackTo(this)

  /**
   * Applies this unit's physical attack damage to the specified target.
   *
   * @param target The target being attacked.
   */
  override def applyAttackTo(target: Target): Unit =
    target.receiveDamage(this.getAttackDamage)

  /** Checks whether this unit can perform a physical attack. */
  override def checkAttackRequirements(): Unit = {}

  /**
   * Moves this unit from its current panel to the destination panel.
   *
   * @param targetPanel  The destination panel.
   * @param currentPanel The origin panel.
   */
  override def executeMove(targetPanel: Panel, currentPanel: Panel): Unit =
    currentPanel.removeUnit(this)
    targetPanel.addUnit(this)

  /**
   * Receives Thunder magic damage if this unit is alive.
   *
   * @param magicDamage The magic damage inflicted by Thunder.
   */
  override def receiveThunder(magicDamage: Int): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"The unit $name is defeated and cannot receive Thunder")
    receiveMagicDamage(magicDamage)

  /** Rejects movement targeting a unit instead of a panel. */
  override def receiveMove(action: Move, source: Source): Unit =
    throw new InvalidTargetException(s"Cannot move to unit $name; destination must be a panel")

  /** Rejects equipping a unit as a weapon. */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    throw new InvalidTargetException(s"Unit $name cannot be equipped as a weapon")

  /** Rejects consuming a unit as a potion. */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    throw new InvalidTargetException(s"Unit $name cannot be consumed as a potion")

  /** Rejects Meteor directly targeting a unit instead of a panel. */
  override def receiveMeteor(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Meteor must target a panel, not unit $name")

  /** Rejects Healing by default unless overridden by a playable character. */
  override def receiveHealing(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"The unit $name cannot receive Healing")

  /** Rejects Purification by default unless overridden by an enemy. */
  override def receivePurification(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"The unit $name cannot receive Purification")

  /** Rejects equipping a sword by default. */
  override def equipSword(sword: Sword): Unit =
    throw new RequirementNotMetException(s"$name cannot equip swords")

  /** Rejects equipping a dagger by default. */
  override def equipDagger(dagger: Dagger): Unit =
    throw new RequirementNotMetException(s"$name cannot equip daggers")

  /** Rejects equipping a bow by default. */
  override def equipBow(bow: Bow): Unit =
    throw new RequirementNotMetException(s"$name cannot equip bows")

  /** Rejects equipping a wand by default. */
  override def equipWand(wand: Wand): Unit =
    throw new RequirementNotMetException(s"$name cannot equip wands")

  /** Rejects equipping a staff by default. */
  override def equipStaff(staff: Staff): Unit =
    throw new RequirementNotMetException(s"$name cannot equip staffs")

  /** Rejects consuming a healing potion by default. */
  override def consumeHealingPotion(potion: HealingPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume healing potions")

  /** Rejects consuming a strength potion by default. */
  override def consumeStrengthPotion(potion: StrengthPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume strength potions")

  /** Rejects consuming a mana potion by default. */
  override def consumeManaPotion(potion: ManaPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume mana potions")

  /** Rejects consuming a magic strength potion by default. */
  override def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume magic strength potions")

  /** Rejects casting Thunder by default. */
  override def castThunder(action: Thunder, target: Target): Unit =
    throw new RequirementNotMetException(s"$name cannot cast dark magic")

  /** Rejects casting Meteor by default. */
  override def castMeteor(action: Meteor, target: Target): Unit =
    throw new RequirementNotMetException(s"$name cannot cast dark magic")

  /** Rejects casting Healing by default. */
  override def castHealing(action: HealingSpell, target: Target): Unit =
    throw new RequirementNotMetException(s"$name cannot cast light magic")

  /** Rejects casting Purification by default. */
  override def castPurification(action: Purification, target: Target): Unit =
    throw new RequirementNotMetException(s"$name cannot cast light magic")

  /** @return A readable summary of the unit's name and HP. */
  override def toString: String = s"$name(HP: $hp/$maxHp)"
