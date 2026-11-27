package cl.uchile.dcc.model.items
import cl.uchile.dcc.model.entities.GameCharacter
/** Represents a Dagger, a fast physical weapon. */
class Dagger(name: String, attackPoints: Int, weight: Int, owner: GameCharacter) extends Weapon(name, attackPoints, weight, owner):
  override def isDagger: Boolean = true