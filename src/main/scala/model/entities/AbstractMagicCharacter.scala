package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.exceptions.RequirementNotMetException
import cl.uchile.dcc.model.items.{MagicStrengthPotion, ManaPotion}

/**
 * Base abstract class for playable magic characters capable of managing mana and casting spells.
 *
 * @param name        The name of the magic character.
 * @param hp          The initial and maximum health points.
 * @param defense     The initial defense points.
 * @param weight      The base weight.
 * @param _manaPoints The initial and maximum mana points.
 */
abstract class AbstractMagicCharacter(name: String, hp: Int, defense: Int, weight: Int, private var _manaPoints: Int)
  extends AbstractCharacter(name, hp, defense, weight) with MagicGameCharacter:

  /** The maximum mana points of this magic character. */
  override val maxMana: Int = math.max(0, _manaPoints)

  private var _magicDamageMultiplier: Double = 1.0

  /** @return The current mana points of this magic character. */
  override def manaPoints: Int = _manaPoints

  /**
   * Validates mana cost and magic weapon requirements and computes effective spell damage.
   * Does not deduct mana until the target accepts the spell.
   *
   * @param manaCost The mana cost required for the spell.
   * @return The effective magic damage including any active Magic Strength Potion boost.
   */
  protected def prepareSpell(manaCost: Int): Int =
    if (_manaPoints < manaCost)
      throw new RequirementNotMetException(s"$name does not have enough mana to cast this spell")
    val weapon = weaponSlot.getOrElse(
      throw new RequirementNotMetException(s"$name needs to equip a magic weapon to cast spells")
    )
    val baseMagicDamage = weapon.magicAttackForSpell
    (baseMagicDamage * _magicDamageMultiplier).toInt

  /**
   * Deducts mana and resets any single-use magic damage multiplier after a spell succeeds.
   *
   * @param manaCost The mana points consumed by the cast spell.
   */
  protected def commitSpell(manaCost: Int): Unit =
    _manaPoints -= manaCost
    _magicDamageMultiplier = 1.0

  /**
   * Consumes a mana potion from inventory, restoring 30% of maximum mana.
   *
   * @param potion The mana potion to consume.
   */
  override def consumeManaPotion(potion: ManaPotion): Unit =
    removeFromInventory(potion)
    val manaRecovered = (maxMana * 0.30).toInt
    _manaPoints = math.min(maxMana, _manaPoints + manaRecovered)

  /**
   * Consumes a magic strength potion from inventory, boosting the next spell's magic damage by 50%.
   *
   * @param potion The magic strength potion to consume.
   */
  override def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Unit =
    removeFromInventory(potion)
    _magicDamageMultiplier = 1.5

  /** @return A readable summary of the magic character's HP and MP. */
  override def toString: String = s"$name(HP: $hp/$maxHp, MP: $manaPoints/$maxMana)"
