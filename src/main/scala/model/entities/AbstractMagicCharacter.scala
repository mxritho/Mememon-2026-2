package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.exceptions.RequirementNotMetException

/** Base abstract class for playable magic characters capable of managing mana and casting spells. */
abstract class AbstractMagicCharacter(name: String, hp: Int, defense: Int, weight: Int, private var _manaPoints: Int) 
  extends AbstractCharacter(name, hp, defense, weight) with MagicGameCharacter:

  override val maxMana: Int = math.max(0, _manaPoints)
  override def manaPoints: Int = _manaPoints

  override def checkMagicRequirements(manaCost: Int): Unit =
    if (_manaPoints < manaCost)
      throw new RequirementNotMetException(s"$name does not have enough mana to cast spells")
    val weapon = weaponSlot.getOrElse(
      throw new RequirementNotMetException(s"$name needs to equip a magic weapon to cast spells")
    )
    weapon.magicAttackForSpell

  override def toString: String = s"$name(HP: $hp/$maxHp, MP: $manaPoints/$maxMana)"
