package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.Weapon

trait WeaponFactory:
  def make(owner: GameCharacter): Weapon