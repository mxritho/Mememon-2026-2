package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{GameCharacter, Thief}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

/**
 * Concrete factory for creating randomized [[Thief]] characters.
 *
 * @param weaponFactories     Compatible weapon factories (defaults to Sword and Dagger).
 * @param potionFactories     Compatible potion factories (defaults to Healing and Strength).
 * @param random              The random number generator used for attributes and equipment.
 * @param initialPotionsCount Number of starting potions in inventory.
 */
class ThiefFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  /**
   * Convenience constructor configuring default compatible weapon and potion factories for a Thief.
   *
   * @param random The random number generator shared across factories.
   */
  def this(random: Random) = this(List(new SwordFactory(random), new DaggerFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory()), random)

  /**
   * Default no-argument constructor using a fresh random number generator.
   */
  def this() = this(new Random())

  private val names: List[String] = List("Locke", "Zidane", "Garrett", "Vex")

  /** @return A new [[Thief]] with randomized HP, defense, and weight. */
  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(70, 96)
    val defense = random.between(8, 16)
    val weight = random.between(25, 41)
    new Thief(name, hp, defense, weight)