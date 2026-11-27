package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Bow, Dagger, Sword}

/**
 * Represents a Knight character capable of equipping swords, daggers, and bows.
 *
 * @param name    The name of the knight.
 * @param hp      The initial health points.
 * @param defense The initial defense points.
 * @param weight  The base weight.
 */
class Knight(name: String, hp: Int, defense: Int, weight: Int)
    extends AbstractCharacter(name, hp, defense, weight):

  /** Equips a sword on this knight. */
  override def equipSword(sword: Sword): Unit = assignWeapon(sword)

  /** Equips a dagger on this knight. */
  override def equipDagger(dagger: Dagger): Unit = assignWeapon(dagger)

  /** Equips a bow on this knight. */
  override def equipBow(bow: Bow): Unit = assignWeapon(bow)
