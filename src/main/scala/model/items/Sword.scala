package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{EquipWeapon, Source}
import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Represents a Sword, a common physical weapon.
 *
 * @param name         The name of the sword.
 * @param attackPoints The physical attack damage.
 * @param weight       The weight of the sword.
 * @param owner        The character who owns this sword.
 */
class Sword(name: String, attackPoints: Int, weight: Int, owner: GameCharacter) extends AbstractWeapon(name, attackPoints, weight, owner):

  /**
   * Dispatches weapon equipping back to the source for a sword.
   *
   * @param action The equip weapon action.
   * @param source The unit attempting to equip this sword.
   */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    source.equipSword(this)
