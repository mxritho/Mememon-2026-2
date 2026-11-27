package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.exceptions.RequirementNotMetException
import cl.uchile.dcc.model.items.Weapon

/** Represents a Knight character. */
class Knight(name: String, hp: Int, defense: Int, weight: Int) extends AbstractCharacter(name, hp, defense, weight):
  override def checkEquipRequeriments(weapon: Weapon): Unit =
    if (!weapon.isSword && !weapon.isDagger && !weapon.isBow)
      throw new RequirementNotMetException(s"$name is a Knight and can only equip swords, daggers, or bows")