package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Base abstract class for magical weapons providing magic attack power.
 *
 * @param name         The name of the weapon.
 * @param attackPoints The physical attack damage of the weapon.
 * @param weight       The weight of the weapon.
 * @param owner        The character who owns this weapon.
 * @param manaPower    The magic attack power provided when casting spells.
 */
abstract class AbstractMagicWeapon(name: String, attackPoints: Int, weight: Int, owner: GameCharacter,override val manaPower: Int) 
  extends AbstractWeapon(name, attackPoints, weight, owner) with MagicWeapon:

  /** @return The magic attack power of this magical weapon for casting spells. */
  override def magicAttackForSpell: Int = manaPower
