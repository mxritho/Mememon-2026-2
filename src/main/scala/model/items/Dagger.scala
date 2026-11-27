package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{EquipWeapon, Source}
import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Represents a Dagger, a fast physical weapon.
 *
 * @param name         The name of the dagger.
 * @param attackPoints The physical attack damage.
 * @param weight       The weight of the dagger.
 * @param owner        The character who owns this dagger.
 */
class Dagger(name: String, attackPoints: Int, weight: Int, owner: GameCharacter) extends AbstractWeapon(name, attackPoints, weight, owner):
  /**
   * Dispatches weapon equipping back to the source for a dagger.
   *
   * @param action The equip weapon action.
   * @param source The unit attempting to equip this dagger.
   */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    source.equipDagger(this)
