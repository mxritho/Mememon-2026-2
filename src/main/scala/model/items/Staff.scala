package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{EquipWeapon, Source}
import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Represents a Staff, a powerful magical weapon used by mages.
 *
 * @param name         The name of the staff.
 * @param attackPoints The physical attack damage.
 * @param weight       The weight of the staff.
 * @param owner        The character who owns this staff.
 * @param manaPower    The magic attack power of the staff.
 */
class Staff(name: String, attackPoints: Int, weight: Int, owner: GameCharacter, manaPower: Int)
    extends AbstractMagicWeapon(name, attackPoints, weight, owner, manaPower):

  /**
   * Dispatches weapon equipping back to the source for a staff.
   *
   * @param action The equip weapon action.
   * @param source The unit attempting to equip this staff.
   */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    source.equipStaff(this)
