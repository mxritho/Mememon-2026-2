package cl.uchile.dcc
package model.entities

/**
 * Contract for playable magic characters that possess mana and can cast spells.
 */
trait MagicGameCharacter extends GameCharacter:
  /** The maximum mana points of the magic character. */
  val maxMana: Int

  /** @return The current mana points of the magic character. */
  def manaPoints: Int
