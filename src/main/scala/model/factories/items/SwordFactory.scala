package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Sword, Weapon}

import scala.util.Random

/**
 * Concrete factory for creating [[Sword]] instances with randomized combat stats.
 *
 * @param random The random number generator used for weapon names and stats.
 */
class SwordFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Iron Sword", "Steel Sword", "Excalibur", "Broadsword")

  /**
   * Creates a randomized [[Sword]] for the specified owner.
   *
   * @param owner The character who owns the sword.
   * @return A new [[Sword]] as a [[Weapon]].
   */
  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(20, 36)
    val weight = random.between(8, 16)
    new Sword(name, attackPoints, weight, owner)