package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{Enemy, GameUnit}

import scala.util.Random

/**
 * Concrete factory for creating randomized [[Enemy]] combat units.
 *
 * @param random The random number generator used for enemy names and combat stats.
 */
class EnemyFactory(private val random: Random = new Random()) extends UnitFactory:
  private val names: List[String] = List("Goblin", "Orc", "Skeleton", "Dark Knight", "Troll")

  /**
   * Creates a randomized [[Enemy]] unit.
   *
   * @return A new [[Enemy]] as a [[GameUnit]].
   */
  override def make(): GameUnit =
    val name = names(random.nextInt(names.length))
    val hp = random.between(50, 101)
    val attack = random.between(15, 31)
    val defense = random.between(5, 16)
    val weight = random.between(20, 51)
    new Enemy(name, hp, attack, defense, weight)