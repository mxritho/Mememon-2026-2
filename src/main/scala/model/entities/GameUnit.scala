package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Source, Target}
import cl.uchile.dcc.model.observer.Subject

/**
 * Base contract for all combat units (characters and enemies) in the game.
 * Extends [[Subject]] so interested observers (such as teams) are notified upon unit defeat.
 */
trait GameUnit extends Target with Source with Subject[GameUnit]:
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
