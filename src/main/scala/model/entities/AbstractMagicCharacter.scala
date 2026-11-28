package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.exceptions.RequirementNotMetException
import cl.uchile.dcc.model.items.{MagicStrengthPotion, ManaPotion}

/** Base abstract class for playable magic characters capable of managing mana and casting spells. */
abstract class AbstractMagicCharacter(name: String, hp: Int, defense: Int, weight: Int, private var _manaPoints: Int)
  extends AbstractCharacter(name, hp, defense, weight) with MagicGameCharacter:

  override val maxMana: Int = math.max(0, _manaPoints)
  private var _magicDamageMultiplier: Double = 1.0

  override def manaPoints: Int = _manaPoints

  override def checkMagicRequirements(manaCost: Int): Unit =
    if (_manaPoints < manaCost)
      throw new RequirementNotMetException(s"$name does not have enough mana to cast spells")
    val weapon = weaponSlot.getOrElse(
      throw new RequirementNotMetException(s"$name needs to equip a magic weapon to cast spells")
    )
    weapon.magicAttackForSpell

  override def consumeManaPotion(potion: ManaPotion): Unit =
    removeFromInventory(potion)
    val manaRecovered = (maxMana * 0.30).toInt
    _manaPoints = math.min(maxMana, _manaPoints + manaRecovered)

  override def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Unit =
    removeFromInventory(potion)
    _magicDamageMultiplier = 1.5

  override def toString: String = s"$name(HP: $hp/$maxHp, MP: $manaPoints/$maxMana)"