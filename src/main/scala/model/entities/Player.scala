package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.observer.{BaseSubject, Observer, Subject}

/**
 * Represents a player that controls a team of combat units.
 *
 * @param _units The list of units belonging to this player.
 */
class Player(private val _units: List[GameUnit] = List(), val name: String = "Player")
  extends BaseSubject[Player] with Observer[GameUnit]:

  _units.foreach(_.attach(this))

  /** @return The list of units owned by the player. */
  def units: List[GameUnit] = _units

  /** @return True if the player has at least one alive unit, false if defeated. */
  def isAlive: Boolean = _units.exists(_.hp > 0)

  override def update(subject: Subject[GameUnit], response: GameUnit): Unit =
    if (!_units.exists(_.hp > 0))
      notifyObservers(this)

  /** @return A readable summary of the player's team status. */
  override def toString: String = s"$name(units: ${_units.size}, alive: $isAlive)"