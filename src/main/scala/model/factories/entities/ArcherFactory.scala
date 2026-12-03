package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{Archer, GameCharacter}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

/**
 * Concrete factory for creating randomized [[Archer]] characters.
 *
 * @param weaponFactories     Compatible weapon factories (defaults to Sword, Bow, and Wand).
 * @param potionFactories     Compatible potion factories (defaults to Healing and Strength).
 * @param random              The random number generator used for attributes and equipment.
 * @param initialPotionsCount Number of starting potions in inventory.
 */
class ArcherFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  /**
   * Convenience constructor configuring default compatible weapon and potion factories for an Archer.
   *
   * @param random The random number generator shared across factories.
   */
  def this(random: Random) =
    this(List(new SwordFactory(random), new BowFactory(random), new WandFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory()), random)

  /**
   * Default no-argument constructor using a fresh random number generator.
   */
  def this() = this(new Random())

  private val names: List[String] = List("Robin", "Legolas", "Sylvanas", "Artemis")

  /** @return A new [[Archer]] with randomized HP, defense, and weight. */
  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(80, 111)
    val defense = random.between(10, 19)
    val weight = random.between(35, 51)
    new Archer(name, hp, defense, weight)