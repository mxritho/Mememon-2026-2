package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Bow, Sword, Wand}

/**
 * Represents an Archer character capable of equipping swords, bows, and wands.
 *
 * @param name    The name of the archer.
 * @param hp      The initial health points.
 * @param defense The initial defense points.
 * @param weight  The base weight.
 */
class Archer(name: String, hp: Int, defense: Int, weight: Int)
    extends AbstractCharacter(name, hp, defense, weight):

  /** Equips a sword on this archer. */
  override def equipSword(sword: Sword): Unit = assignWeapon(sword)

  /** Equips a bow on this archer. */
  override def equipBow(bow: Bow): Unit = assignWeapon(bow)

  /** Equips a wand on this archer. */
  override def equipWand(wand: Wand): Unit = assignWeapon(wand)
