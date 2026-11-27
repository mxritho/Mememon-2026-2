package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Healing, Purification, Source}
import cl.uchile.dcc.model.exceptions.InvalidTargetException

/** Represents an enemy combat unit in the game. */
class Enemy(name: String, hp: Int, val attack: Int, override val defense: Int, weight: Int)
  extends AbstractUnit(name, hp, weight):

  override def actionBar: Double = weight.toDouble

  override def getAttackDamage: Int = this.attack

  override def receiveHealing(action: Healing, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive actions")
    throw new InvalidTargetException(s"The unit $name is an enemy and cannot be healed")

  override def receivePurification(action: Purification, source: Source): Unit =
    if (this.hp <= 0)
      throw new InvalidTargetException(s"$name is defeated and cannot receive Purification")