package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Dagger, Sword}

/**
 * Represents a Thief character capable of equipping swords and daggers.
 *
 * @param name    The name of the thief.
 * @param hp      The initial health points.
 * @param defense The initial defense points.
 * @param weight  The base weight.
 */
class Thief(name: String, hp: Int, defense: Int, weight: Int)
    extends AbstractCharacter(name, hp, defense, weight):

  /** Equips a sword on this thief. */
  override def equipSword(sword: Sword): Unit = assignWeapon(sword)

  /** Equips a dagger on this thief. */
  override def equipDagger(dagger: Dagger): Unit = assignWeapon(dagger)
