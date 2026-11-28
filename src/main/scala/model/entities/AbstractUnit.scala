package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.*
import cl.uchile.dcc.model.map.Panel


/** Base abstract class for all combat units, providing shared combat and movement logic. */
abstract class AbstractUnit(override val name: String, private var _hp: Int, override val weight: Int) extends GameUnit:

  override val maxHp: Int = math.max(0, _hp)

  override def hp: Int = _hp

  protected def modifyHp(delta: Int): Unit =
    _hp = math.max(0, math.min(maxHp, _hp + delta))

  def getAttackDamage: Int

  override def availableActions: List[Action] = List(new Attack())

  override def findAction(actionName: String): Option[Action] =
    availableActions.find(_.name == actionName)

  override def receiveAction(action: Action, source: Source): Unit =
    action.doAction(source, this)

  override def receiveDamage(damage: Int): Unit =
    val actualDamage = math.max(0, damage - defense)
    modifyHp(-actualDamage)

  override def executeAction(action: Action, target: Target): Unit =
    if (this.hp <= 0)
      throw new RequirementNotMetException(s"The unit $name is defeated and cannot perform actions")
    action.doAction(this, target)

  override def receiveAttack(action: Attack, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"The unit $name is already defeated and cannot be attacked")
    source.applyAttackTo(this)

  override def applyAttackTo(target: Target): Unit =
    target.receiveDamage(this.getAttackDamage)

  override def checkAttackRequirements(): Unit = {}

  override def checkMagicRequirements(manaCost: Int): Unit =
    throw new RequirementNotMetException(s"$name cannot cast spells")

  override def executeMove(targetPanel: Panel, currentPanel: Panel): Unit =
    currentPanel.removeUnit(this)
    targetPanel.addUnit(this)

  override def receiveThunder(action: Thunder, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"The unit $name is defeated and cannot receive Thunder")

  override def receiveMeteor(action: Meteor, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"The unit $name is defeated and cannot receive Meteor")

  override def receiveMove(action: Move, source: Source): Unit =
    throw new InvalidTargetException(s"Cannot move to unit $name; destination must be a panel")

  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    throw new InvalidTargetException(s"Unit $name cannot be equipped as a weapon")

  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    throw new InvalidTargetException(s"Unit $name cannot be consumed as a potion")

  override def receiveHealing(action: Healing, source: Source): Unit =
    throw new InvalidTargetException(s"The unit $name cannot receive Healing")

  override def receivePurification(action: Purification, source: Source): Unit =
    throw new InvalidTargetException(s"The unit $name cannot receive Purification")

  override def equipSword(sword: Sword): Unit =
    throw new RequirementNotMetException(s"$name cannot equip swords")

  override def equipDagger(dagger: Dagger): Unit =
    throw new RequirementNotMetException(s"$name cannot equip daggers")

  override def equipBow(bow: Bow): Unit =
    throw new RequirementNotMetException(s"$name cannot equip bows")

  override def equipWand(wand: Wand): Unit =
    throw new RequirementNotMetException(s"$name cannot equip wands")

  override def equipStaff(staff: Staff): Unit =
    throw new RequirementNotMetException(s"$name cannot equip staffs")

  override def consumeHealingPotion(potion: HealingPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume healing potions")

  override def consumeStrengthPotion(potion: StrengthPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume strength potions")

  override def consumeManaPotion(potion: ManaPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume mana potions")

  override def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Unit =
    throw new RequirementNotMetException(s"$name cannot consume magic strength potions")

  override def toString: String = s"$name(HP: $hp/$maxHp)"