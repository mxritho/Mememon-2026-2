package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Contract for all weapons that can be equipped by characters.
 */
trait Weapon extends Item:
  /** The physical attack damage points of the weapon. */
  val attackPoints: Int

  /** The weight of the weapon, which affects the character's action bar. */
  val weight: Int

  /** The character who owns this weapon. */
  val owner: GameCharacter

  /**
   * Returns the magic attack points used when casting a spell with this weapon.
   * Non-magical weapons throw a RequirementNotMetException.
   *
   * @return The magic attack power of the weapon.
   */
  def magicAttackForSpell: Int
