package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Bow, Weapon}

import scala.util.Random

/**
 * Concrete factory for creating [[Bow]] instances with randomized combat stats.
 *
 * @param random The random number generator used for weapon names and stats.
 */
class BowFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Short Bow", "Long Bow", "Composite Bow", "Hunter Bow")

  /**
   * Creates a randomized [[Bow]] for the specified owner.
   *
   * @param owner The character who owns the bow.
   * @return A new [[Bow]] as a [[Weapon]].
   */
  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(15, 29)
    val weight = random.between(6, 13)
    new Bow(name, attackPoints, weight, owner)