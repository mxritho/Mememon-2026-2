package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Bow, Staff, Wand}

/** Represents a White Mage character capable of equipping bows, wands, and staffs. */
class WhiteMage(name: String, hp: Int, defense: Int, weight: Int, manaPoints: Int)
  extends AbstractMagicCharacter(name, hp, defense, weight, manaPoints):

  override def equipBow(bow: Bow): Unit = assignWeapon(bow)

  override def equipWand(wand: Wand): Unit = assignWeapon(wand)

  override def equipStaff(staff: Staff): Unit = assignWeapon(staff)
