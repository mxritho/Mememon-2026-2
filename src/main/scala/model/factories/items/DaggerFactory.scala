package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Dagger, Weapon}

import scala.util.Random

/**
 * Concrete factory for creating [[Dagger]] instances with randomized combat stats.
 *
 * @param random The random number generator used for weapon names and stats.
 */
class DaggerFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Iron Dagger", "Shadow Dagger", "Quick Blade", "Silver Dirk")

  /**
   * Creates a randomized [[Dagger]] for the specified owner.
   *
   * @param owner The character who owns the dagger.
   * @return A new [[Dagger]] as a [[Weapon]].
   */
  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(12, 23)
    val weight = random.between(3, 8)
    new Dagger(name, attackPoints, weight, owner)