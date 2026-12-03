package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Item, Weapon}

/**
 * Contract for playable characters that can equip weapons and hold an inventory of items.
 */
trait GameCharacter extends GameUnit:
  /** @return An Option containing the currently equipped weapon, or None if unarmed. */
  def weaponSlot: Option[Weapon]

  /** @return The list of usable items currently stored in the character's inventory. */
  def inventory: List[Item]

  /**
   * Adds an item to the character's inventory.
   *
   * @param item The item to add.
   */
  def addItem(item: Item): Unit

  /**
   * Unequips the currently equipped weapon, leaving the weapon slot empty.
   */
  def unequipWeapon(): Unit
