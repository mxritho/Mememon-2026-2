package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{EquipWeapon, Source}
import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Represents a Bow, a ranged physical weapon.
 *
 * @param name         The name of the bow.
 * @param attackPoints The physical attack damage.
 * @param weight       The weight of the bow.
 * @param owner        The character who owns this bow.
 */
class Bow(name: String, attackPoints: Int, weight: Int, owner: GameCharacter) extends AbstractWeapon(name, attackPoints, weight, owner):

  /**
   * Dispatches weapon equipping back to the source for a bow.
   *
   * @param action The equip weapon action.
   * @param source The unit attempting to equip this bow.
   */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    source.equipBow(this)
