package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.exceptions.InvalidTargetException

/**
 * Base abstract class for all items, providing default rejection for invalid actions.
 *
 * @param name The name of the item.
 */
abstract class AbstractItem(override val name: String) extends Item:

  /**
   * Delegates the incoming action back to the action using double dispatch.
   *
   * @param action The action received by this item.
   * @param source The source performing the action.
   */
  override def receiveAction(action: Action, source: Source): Unit =
    action.doAction(source, this)

  /** Rejects physical damage against an item. */
  override def receiveDamage(damage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive damage")

  /** Rejects magic damage against an item. */
  override def receiveMagicDamage(damage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive magic damage")

  /** Rejects physical attacks against an item. */
  override def receiveAttack(action: Attack, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be attacked")

  /** Rejects movement actions targeting an item. */
  override def receiveMove(action: Move, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be moved to")

  /** Rejects weapon equipping by default unless overridden by a concrete weapon. */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be equipped as a weapon")

  /** Rejects potion consumption by default unless overridden by a concrete potion. */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be consumed as a potion")

  /** Rejects Thunder spell against an item. */
  override def receiveThunder(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Thunder")

  /** Rejects Meteor spell against an item. */
  override def receiveMeteor(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Meteor")

  /** Rejects Healing spell against an item. */
  override def receiveHealing(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Healing")

  /** Rejects Purification spell against an item. */
  override def receivePurification(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Purification")

  /** @return The name of the item as its string representation. */
  override def toString: String = name
