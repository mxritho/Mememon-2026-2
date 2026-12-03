package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Action, Attack, ConsumePotion, EquipWeapon}
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.{HealingPotion, Item, StrengthPotion, Weapon}

/**
 * Base abstract class for playable characters with weapon slots and item inventories.
 *
 * @param name     The name of the character.
 * @param hp       The initial and maximum health points.
 * @param _defense The initial defense points of the character.
 * @param weight   The base weight of the character.
 */
abstract class AbstractCharacter(name: String, hp: Int, private var _defense: Int, weight: Int)
  extends AbstractUnit(name, hp, weight) with GameCharacter:

  private var _weaponSlot: Option[Weapon] = None
  private var _inventory: List[Item] = List()

  /** @return The current defense points of the character. */
  override def defense: Int = _defense

  /** @return The weapon currently equipped by the character, if any. */
  override def weaponSlot: Option[Weapon] = _weaponSlot

  /** @return The list of usable items currently in the character's inventory. */
  override def inventory: List[Item] = _inventory

  /**
   * Adds an item to the character's inventory.
   *
   * @param item The item to store.
   */
  override def addItem(item: Item): Unit =
    _inventory = item :: _inventory

  /**
   * Equips a validated weapon into the character's weapon slot.
   *
   * @param weapon The weapon to assign.
   */
  protected def assignWeapon(weapon: Weapon): Unit =
    if (this.hp <= 0)
      throw new RequirementNotMetException(s"$name is defeated and cannot equip weapons")
    _weaponSlot = Some(weapon)

  /**
   * Unequips the currently equipped weapon, leaving the weapon slot empty.
   */
  override def unequipWeapon(): Unit =
    _weaponSlot = None

  /**
   * Validates that an item exists in this character's inventory and removes that instance.
   *
   * @param item The item to consume from the inventory.
   */
  protected def removeFromInventory(item: Item): Unit =
    if (this.hp <= 0)
      throw new RequirementNotMetException(s"$name is defeated and cannot consume items")
    if (!_inventory.exists(_ eq item))
      throw new RequirementNotMetException(s"$name does not have ${item.name} in inventory")
    _inventory = _inventory.filterNot(_ eq item)

  /**
   * Calculates the character's maximum action bar based on character and weapon weight.
   *
   * @return The maximum action bar capacity.
   */
  override def actionBar: Double =
    weight + 0.5 * weaponSlot.map(_.weight).getOrElse(0)

  /** @return The physical attack points of the equipped weapon, or 0 if unarmed. */
  override def getAttackDamage: Int =
    weaponSlot.map(_.attackPoints).getOrElse(0)

  /**
   * Validates that the character has an equipped weapon before attacking.
   */
  override def checkAttackRequirements(): Unit =
    if (weaponSlot.isEmpty)
      throw new RequirementNotMetException(s"$name cannot attack without an equipped weapon")

  /**
   * Consumes a healing potion from inventory, restoring 20% of maximum HP.
   *
   * @param potion The healing potion to consume.
   */
  override def consumeHealingPotion(potion: HealingPotion): Unit =
    removeFromInventory(potion)
    val healAmount = (maxHp * 0.20).toInt
    modifyHp(healAmount)

  /**
   * Consumes a strength potion from inventory, increasing defense by 15%.
   *
   * @param potion The strength potion to consume.
   */
  override def consumeStrengthPotion(potion: StrengthPotion): Unit =
    removeFromInventory(potion)
    val defenseBoost = (_defense * 0.15).toInt
    _defense += defenseBoost

  /**
   * Receives the Healing light magic spell, restoring 20% of max HP plus magicDamage / 4.
   *
   * @param magicDamage The magic attack power of the caster's weapon.
   */
  override def receiveHealing(magicDamage: Int): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive Healing")
    val healAmount = (maxHp * 0.20).toInt + (magicDamage / 4)
    modifyHp(healAmount)

  /** Rejects Purification because only enemies can be purified. */
  override def receivePurification(magicDamage: Int): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive actions")
    throw new InvalidTargetException(s"$name is a character and cannot receive Purification")

  /** @return The base actions available to playable characters. */
  override def availableActions: List[Action] =
    List(new Attack(), new EquipWeapon(), new ConsumePotion())
