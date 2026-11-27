package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{EquipWeapon, Healing, Purification, Source}
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.{Potion, Weapon}

/** Base abstract class for playable characters with weapon slots and potion inventories. */
abstract class AbstractCharacter(name: String, hp: Int, private var _defense: Int, weight: Int)
  extends AbstractUnit(name, hp, weight) with GameCharacter:

  private var _weaponSlot: Option[Weapon] = None
  private var _inventory: List[Potion] = List()

  override def defense: Int = _defense
  override def weaponSlot: Option[Weapon] = _weaponSlot
  override def inventory: List[Potion] = _inventory

  def checkEquipRequeriments(weapon: Weapon): Unit

  override def actionBar: Double =
    weight + 0.5 * weaponSlot.map(_.weight).getOrElse(0)

  def equipWeapon(weapon: Weapon): Unit =
    _weaponSlot = Some(weapon)

  override def getAttackDamage: Int =
    weaponSlot.map(_.attackPoints).getOrElse(0)

  override def checkAttackRequirements(): Unit =
    if (weaponSlot.isEmpty)
      throw new RequirementNotMetException(s"$name cannot attack without an equipped weapon")

  override def receivePurification(action: Purification, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive actions")
    throw new InvalidTargetException(s"$name is a character and cannot receive Purification")

  override def receiveHealing(action: Healing, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive Healing")

  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot equip weapons")
    this.checkEquipRequeriments(action.weaponToEquip)
    this.equipWeapon(action.weaponToEquip)