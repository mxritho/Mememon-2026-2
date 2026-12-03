package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Action, Meteor, Target, Thunder}
import cl.uchile.dcc.model.items.{Dagger, Staff, Wand}

/**
 * Represents a Black Mage character capable of equipping daggers, wands, and staffs,
 * and casting dark magic spells (Thunder and Meteor).
 *
 * @param name       The name of the black mage.
 * @param hp         The initial health points.
 * @param defense    The initial defense points.
 * @param weight     The base weight.
 * @param manaPoints The initial mana points.
 */
class BlackMage(name: String, hp: Int, defense: Int, weight: Int, manaPoints: Int)
  extends AbstractMagicCharacter(name, hp, defense, weight, manaPoints):

  /** Equips a dagger on this black mage. */
  override def equipDagger(dagger: Dagger): Unit = assignWeapon(dagger)

  /** Equips a wand on this black mage. */
  override def equipWand(wand: Wand): Unit = assignWeapon(wand)

  /** Equips a staff on this black mage. */
  override def equipStaff(staff: Staff): Unit = assignWeapon(staff)

  /**
   * Casts the dark magic spell Thunder on a target unit for 20 mana.
   *
   * @param action The Thunder spell action.
   * @param target The target unit.
   */
  override def castThunder(action: Thunder, target: Target): Unit =
    val manaCost = 20
    val magicDamage = prepareSpell(manaCost)
    target.receiveThunder(magicDamage)
    commitSpell(manaCost)

  /**
   * Casts the dark magic spell Meteor on a target panel for 50 mana.
   *
   * @param action The Meteor spell action.
   * @param target The target panel.
   */
  override def castMeteor(action: Meteor, target: Target): Unit =
    val manaCost = 50
    val magicDamage = prepareSpell(manaCost)
    target.receiveMeteor(magicDamage)
    commitSpell(manaCost)

  /** @return The actions available to a Black Mage, including dark magic spells. */
  override def availableActions: List[Action] =
    super.availableActions ++ List(new Thunder(), new Meteor())
