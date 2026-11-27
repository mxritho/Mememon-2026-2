package cl.uchile.dcc
package model.entities

/**
 * Represents a player that controls a team of combat units.
 *
 * @param _units The list of units belonging to this player.
 */
class Player(private val _units: List[GameUnit] = List()):

  /** @return The list of units owned by the player. */
  def units: List[GameUnit] = _units

  /** @return True if the player has at least one alive unit, false if defeated. */
  def isAlive: Boolean = _units.exists(_.hp > 0)

  /** @return A readable summary of the player's team status. */
  override def toString: String = s"Player(units: ${_units.size}, alive: $isAlive)"
