package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Action, HealingSpell, Purification, Target}
import cl.uchile.dcc.model.items.{Bow, Staff, Wand}

/**
 * Represents a White Mage character capable of equipping bows, wands, and staffs,
 * and casting light magic spells (Healing and Purification).
 *
 * @param name       The name of the white mage.
 * @param hp         The initial health points.
 * @param defense    The initial defense points.
 * @param weight     The base weight.
 * @param manaPoints The initial mana points.
 */
class WhiteMage(name: String, hp: Int, defense: Int, weight: Int, manaPoints: Int)
  extends AbstractMagicCharacter(name, hp, defense, weight, manaPoints):

  /** Equips a bow on this white mage. */
  override def equipBow(bow: Bow): Unit = assignWeapon(bow)

  /** Equips a wand on this white mage. */
  override def equipWand(wand: Wand): Unit = assignWeapon(wand)

  /** Equips a staff on this white mage. */
  override def equipStaff(staff: Staff): Unit = assignWeapon(staff)

  /**
   * Casts the light magic spell Healing on a target character for 15 mana.
   *
   * @param action The Healing spell action.
   * @param target The target character.
   */
  override def castHealing(action: HealingSpell, target: Target): Unit =
    val manaCost = 15
    val magicDamage = prepareSpell(manaCost)
    target.receiveHealing(magicDamage)
    commitSpell(manaCost)

  /**
   * Casts the light magic spell Purification on a target enemy for 25 mana.
   *
   * @param action The Purification spell action.
   * @param target The target enemy.
   */
  override def castPurification(action: Purification, target: Target): Unit =
    val manaCost = 25
    val magicDamage = prepareSpell(manaCost)
    target.receivePurification(magicDamage)
    commitSpell(manaCost)

  /** @return The actions available to a White Mage, including light magic spells. */
  override def availableActions: List[Action] =
    super.availableActions ++ List(new HealingSpell(), new Purification())
