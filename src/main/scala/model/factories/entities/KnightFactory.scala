package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{GameCharacter, Knight}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

class KnightFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2) extends
  AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  def this(random: Random) =
    this(List(new SwordFactory(random), new DaggerFactory(random), new BowFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory()), random)

  def this() = this(new Random())

  private val names: List[String] = List("Arthur", "Lancelot", "Gawain", "Beatrix")

  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(100, 141)
    val defense = random.between(15, 26)
    val weight = random.between(50, 71)
    new Knight(name, hp, defense, weight)