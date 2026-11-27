package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.items.{Potion, Weapon}

/** Contract for playable characters that can equip/unequip weapons and hold potions. */
trait GameCharacter extends GameUnit:
  def weaponSlot: Option[Weapon]

  def inventory: List[Potion]

  def unequipWeapon(): Unit
