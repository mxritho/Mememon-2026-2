package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.items.Weapon

/**
 * Action that allows a character to equip a target weapon.
 *
 * @param usables The list of weapons available to be equipped.
 */
class EquipWeapon(val usables: List[Weapon] = List()) extends AbstractAction("Equip Weapon"):

  /**
   * Dispatches the equip weapon action to the target weapon.
   *
   * @param source The unit attempting to equip the weapon.
   * @param target The target weapon to equip.
   */
  override def doAction(source: Source, target: Target): Unit =
    target.receiveEquipWeapon(this, source)
