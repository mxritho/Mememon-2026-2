package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{GameCharacter, WhiteMage}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

class WhiteMageFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  def this(random: Random) =
    this(List(new WandFactory(random), new StaffFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory(), new ManaPotionFactory(), new MagicStrengthPotionFactory()), random)

  def this() = this(new Random())

  private val names: List[String] = List("Yuna", "Aerith", "Garnet", "Rosa")

  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(65, 91)
    val defense = random.between(10, 18)
    val weight = random.between(28, 44)
    val mana = random.between(120, 181)
    new WhiteMage(name, hp, defense, weight, mana)