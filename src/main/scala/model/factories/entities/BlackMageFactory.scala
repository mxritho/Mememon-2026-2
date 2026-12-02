package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{BlackMage, GameCharacter}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

class BlackMageFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  def this(random: Random) =
    this(
      List(new WandFactory(random), new StaffFactory(random)),
      List(new HealingPotionFactory(), new StrengthPotionFactory(), new ManaPotionFactory(), new MagicStrengthPotionFactory()), random)

  def this() = this(new Random())

  private val names: List[String] = List("Vivi", "Lulu", "Kefka", "Morgana")

  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(60, 86)
    val defense = random.between(8, 16)
    val weight = random.between(25, 41)
    val mana = random.between(100, 161)
    new BlackMage(name, hp, defense, weight, mana)