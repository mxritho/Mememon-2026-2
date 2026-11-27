package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Source, Target}

/**
 * Base contract for all combat units (characters and enemies) in the game.
 */
trait GameUnit extends Target with Source:
  /** The base weight of the unit, used to calculate turn speed. */
  val weight: Int

  /** The maximum health points of the unit. */
  val maxHp: Int

  /** @return The current health points (HP) of the unit. */
  def hp: Int

  /** @return The defense points of the unit. */
  def defense: Int

  /**
   * Calculates the maximum action bar capacity for this unit's turn.
   *
   * @return The maximum action bar value as a Double.
   */
  def actionBar: Double
