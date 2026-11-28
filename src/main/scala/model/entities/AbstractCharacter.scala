package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.{HealingPotion, Item, StrengthPotion, Weapon}

/** Base abstract class for playable characters with weapon slots and item inventories. */
abstract class AbstractCharacter(name: String, hp: Int, private var _defense: Int, weight: Int)
  extends AbstractUnit(name, hp, weight) with GameCharacter:

  private var _weaponSlot: Option[Weapon] = None
  private var _inventory: List[Item] = List()

  override def defense: Int = _defense

  override def weaponSlot: Option[Weapon] = _weaponSlot

  override def inventory: List[Item] = _inventory

  override def addItem(item: Item): Unit =
    _inventory = item :: _inventory

  protected def assignWeapon(weapon: Weapon): Unit =
    if (this.hp <= 0)
      throw new RequirementNotMetException(s"$name is defeated and cannot equip weapons")
    _weaponSlot = Some(weapon)

  override def unequipWeapon(): Unit =
    _weaponSlot = None

  protected def removeFromInventory(item: Item): Unit =
    if (this.hp <= 0)
      throw new RequirementNotMetException(s"$name is defeated and cannot consume items")
    if (!_inventory.exists(_ eq item))
      throw new RequirementNotMetException(s"$name does not have ${item.name} in inventory")
    _inventory = _inventory.filterNot(_ eq item)

  override def actionBar: Double =
    weight + 0.5 * weaponSlot.map(_.weight).getOrElse(0)

  override def getAttackDamage: Int =
    weaponSlot.map(_.attackPoints).getOrElse(0)

  override def checkAttackRequirements(): Unit =
    if (weaponSlot.isEmpty)
      throw new RequirementNotMetException(s"$name cannot attack without an equipped weapon")

  override def consumeHealingPotion(potion: HealingPotion): Unit =
    removeFromInventory(potion)
    val healAmount = (maxHp * 0.20).toInt
    modifyHp(healAmount)

  override def consumeStrengthPotion(potion: StrengthPotion): Unit =
    removeFromInventory(potion)
    val defenseBoost = (_defense * 0.15).toInt
    _defense += defenseBoost

  override def receivePurification(action: Purification, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive actions")
    throw new InvalidTargetException(s"$name is a character and cannot receive Purification")

  override def receiveHealing(action: Healing, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive Healing")

  override def availableActions: List[Action] =
    List(new Attack(), new EquipWeapon(), new ConsumePotion())