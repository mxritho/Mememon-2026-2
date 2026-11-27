package cl.uchile.dcc.model.items
import cl.uchile.dcc.model.actions.{EquipWeapon, Source}
import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Represents a Wand, a magical weapon used by mages and archers.
 *
 * @param name         The name of the wand.
 * @param attackPoints The physical attack damage.
 * @param weight       The weight of the wand.
 * @param owner        The character who owns this wand.
 * @param manaPower    The magic attack power of the wand.
 */
class Wand(name: String, attackPoints: Int, weight: Int, owner: GameCharacter, manaPower: Int)
    extends AbstractMagicWeapon(name, attackPoints, weight, owner, manaPower):

  /**
   * Dispatches weapon equipping back to the source for a wand.
   *
   * @param action The equip weapon action.
   * @param source The unit attempting to equip this wand.
   */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    source.equipWand(this)
