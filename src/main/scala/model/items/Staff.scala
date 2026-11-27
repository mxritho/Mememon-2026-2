package cl.uchile.dcc.model.items
import cl.uchile.dcc.model.entities.GameCharacter
/** Represents a Staff, a powerful magical weapon. */
class Staff(name: String, attackPoints: Int, weight: Int, owner: GameCharacter, manaPower: Int) 
  extends MagicWeapon(name, attackPoints, weight, owner, manaPower):
  
  override def isStaff: Boolean = true