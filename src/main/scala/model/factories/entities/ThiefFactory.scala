package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{GameCharacter, Thief}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

class ThiefFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  def this(random: Random) = this(List(new SwordFactory(random), new DaggerFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory()), random)

  def this() = this(new Random())

  private val names: List[String] = List("Locke", "Zidane", "Garrett", "Vex")

  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(70, 96)
    val defense = random.between(8, 16)
    val weight = random.between(25, 41)
    new Thief(name, hp, defense, weight)