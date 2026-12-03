package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{GameCharacter, WhiteMage}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

/**
 * Concrete factory for creating randomized [[WhiteMage]] characters equipped with magic weapons and potions.
 *
 * @param weaponFactories     Compatible weapon factories (defaults to Wand and Staff).
 * @param potionFactories     Compatible potion factories (defaults to all common and magical potions).
 * @param random              The random number generator used for attributes and equipment.
 * @param initialPotionsCount Number of starting potions in inventory.
 */
class WhiteMageFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  /**
   * Convenience constructor configuring default compatible weapon and potion factories for a White Mage.
   *
   * @param random The random number generator shared across factories.
   */
  def this(random: Random) =
    this(List(new WandFactory(random), new StaffFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory(), new ManaPotionFactory(), new MagicStrengthPotionFactory()), random)

  /**
   * Default no-argument constructor using a fresh random number generator.
   */
  def this() = this(new Random())

  private val names: List[String] = List("Yuna", "Aerith", "Garnet", "Rosa")

  /** @return A new [[WhiteMage]] with randomized HP, defense, weight, and mana. */
  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(65, 91)
    val defense = random.between(10, 18)
    val weight = random.between(28, 44)
    val mana = random.between(120, 181)
    new WhiteMage(name, hp, defense, weight, mana)