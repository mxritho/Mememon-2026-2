package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.exceptions.RequirementNotMetException

/**
 * Base abstract class for all weapons in the game.
 *
 * @param name         The name of the weapon.
 * @param attackPoints The physical attack damage the weapon deals.
 * @param weight       The weight of the weapon, affecting turn speed.
 * @param owner        The character who owns this weapon.
 */
abstract class AbstractWeapon(name: String, override val attackPoints: Int, override val weight: Int, override val owner: GameCharacter)
  extends AbstractItem(name) with Weapon:

  /**
   * Rejects spell casting by default for non-magical weapons.
   *
   * @return Never returns for common weapons; throws RequirementNotMetException.
   */
  override def magicAttackForSpell: Int =
    throw new RequirementNotMetException(s"Weapon $name is not a magic weapon and cannot cast spells")
