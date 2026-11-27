package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{Action, Attack, ConsumePotion, EquipWeapon, Healing, Meteor, Move, Purification, Source, Thunder}
import cl.uchile.dcc.model.exceptions.InvalidTargetException

/** Base abstract class for all items, rejecting invalid actions by default. */
abstract class AbstractItem(override val name: String) extends Item:

  override def receiveAction(action: Action, source: Source): Unit =
    action.doAction(source, this)

  override def receiveDamage(damage: Int): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive damage")

  override def receiveAttack(action: Attack, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be attacked")

  override def receiveMove(action: Move, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be moved to")

  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be equipped as a weapon")

  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot be consumed as a potion")

  override def receiveThunder(action: Thunder, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Thunder")

  override def receiveMeteor(action: Meteor, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Meteor")

  override def receiveHealing(action: Healing, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Healing")

  override def receivePurification(action: Purification, source: Source): Unit =
    throw new InvalidTargetException(s"Item $name cannot receive Purification")

  override def toString: String = name
