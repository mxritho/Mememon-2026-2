package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Staff, Weapon}

import scala.util.Random

/**
 * Concrete factory for creating [[Staff]] instances with randomized physical and magic stats.
 *
 * @param random The random number generator used for weapon names and stats.
 */
class StaffFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Wizard Staff", "Astral Staff", "Sage Staff", "Dragon Staff")

  /**
   * Creates a randomized [[Staff]] for the specified owner.
   *
   * @param owner The character who owns the staff.
   * @return A new [[Staff]] as a [[Weapon]].
   */
  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(10, 19)
    val weight = random.between(7, 13)
    val manaPower = random.between(30, 51)
    new Staff(name, attackPoints, weight, owner, manaPower)