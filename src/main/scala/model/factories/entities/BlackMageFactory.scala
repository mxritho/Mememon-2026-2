package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{BlackMage, GameCharacter}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

/**
 * Concrete factory for creating randomized [[BlackMage]] characters equipped with magic weapons and potions.
 *
 * @param weaponFactories     Compatible weapon factories (defaults to Wand and Staff).
 * @param potionFactories     Compatible potion factories (defaults to all common and magical potions).
 * @param random              The random number generator used for attributes and equipment.
 * @param initialPotionsCount Number of starting potions in inventory.
 */
class BlackMageFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  /**
   * Convenience constructor configuring default compatible weapon and potion factories for a Black Mage.
   *
   * @param random The random number generator shared across factories.
   */
  def this(random: Random) =
    this(
      List(new WandFactory(random), new StaffFactory(random)),
      List(new HealingPotionFactory(), new StrengthPotionFactory(), new ManaPotionFactory(), new MagicStrengthPotionFactory()), random)

  /**
   * Default no-argument constructor using a fresh random number generator.
   */
  def this() = this(new Random())

  private val names: List[String] = List("Vivi", "Lulu", "Kefka", "Morgana")

  /** @return A new [[BlackMage]] with randomized HP, defense, weight, and mana. */
  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(60, 86)
    val defense = random.between(8, 16)
    val weight = random.between(25, 41)
    val mana = random.between(100, 161)
    new BlackMage(name, hp, defense, weight, mana)