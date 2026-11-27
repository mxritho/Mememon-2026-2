package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Dagger, Staff, Wand}

/** Represents a Black Mage character capable of equipping daggers, wands, and staffs. */
class BlackMage(name: String, hp: Int, defense: Int, weight: Int, manaPoints: Int)
  extends AbstractMagicCharacter(name, hp, defense, weight, manaPoints):

  override def equipDagger(dagger: Dagger): Unit = assignWeapon(dagger)

  override def equipWand(wand: Wand): Unit = assignWeapon(wand)

  override def equipStaff(staff: Staff): Unit = assignWeapon(staff)
