package cl.uchile.dcc.model.items
import cl.uchile.dcc.model.entities.GameCharacter
/** Represents a Sword, a common physical weapon. */
class Sword(name: String, attackPoints: Int, weight: Int, owner: GameCharacter) extends Weapon(name, attackPoints, weight, owner):
  override def isSword: Boolean = true
