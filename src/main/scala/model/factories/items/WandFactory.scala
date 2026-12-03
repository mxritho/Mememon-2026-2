package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Wand, Weapon}

import scala.util.Random

/**
 * Concrete factory for creating [[Wand]] instances with randomized physical and magic stats.
 *
 * @param random The random number generator used for weapon names and stats.
 */
class WandFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Oak Wand", "Crystal Wand", "Arcane Wand", "Elder Wand")

  /**
   * Creates a randomized [[Wand]] for the specified owner.
   *
   * @param owner The character who owns the wand.
   * @return A new [[Wand]] as a [[Weapon]].
   */
  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(6, 13)
    val weight = random.between(3, 7)
    val manaPower = random.between(20, 36)
    new Wand(name, attackPoints, weight, owner, manaPower)