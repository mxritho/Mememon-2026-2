package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.Weapon

/**
 * Factory Method contract for creating weapons assigned to a playable character.
 */
trait WeaponFactory:
  /**
   * Creates a new weapon owned by the specified character.
   *
   * @param owner The character who will own the created weapon.
   * @return A newly instantiated [[Weapon]].
   */
  def make(owner: GameCharacter): Weapon