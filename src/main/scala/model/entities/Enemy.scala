package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.exceptions.InvalidTargetException

/**
 * Represents an enemy combat unit in the game.
 *
 * @param name    The name of the enemy.
 * @param hp      The initial health points.
 * @param attack  The base physical attack damage.
 * @param defense The defense points.
 * @param weight  The base weight used for action bar calculation.
 */
class Enemy(name: String, hp: Int, val attack: Int, override val defense: Int, weight: Int)
  extends AbstractUnit(name, hp, weight):

  /** @return The maximum action bar capacity, equal to the enemy's weight. */
  override def actionBar: Double = weight.toDouble

  /** @return The enemy's physical attack damage. */
  override def getAttackDamage: Int = attack

  /** Rejects Healing because enemies cannot be healed. */
  override def receiveHealing(magicDamage: Int): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive actions")
    throw new InvalidTargetException(s"The unit $name is an enemy and cannot be healed")

  /**
   * Receives the Purification spell, reducing HP by 15% of current HP plus magicDamage / 2.
   *
   * @param magicDamage The magic attack power of the caster's weapon.
   */
  override def receivePurification(magicDamage: Int): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive Purification")
    val damage = (this.hp * 0.15).toInt + (magicDamage / 2)
    receiveMagicDamage(damage)
