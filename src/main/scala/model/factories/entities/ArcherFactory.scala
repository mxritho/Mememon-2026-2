package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.{Archer, GameCharacter}
import cl.uchile.dcc.model.factories.items.*

import scala.util.Random

class ArcherFactory(weaponFactories: List[WeaponFactory], potionFactories: List[PotionFactory], random: Random, initialPotionsCount: Int = 2)
  extends AbstractCharacterFactory(weaponFactories, potionFactories, random, initialPotionsCount):

  def this(random: Random) =
    this(List(new SwordFactory(random), new BowFactory(random), new WandFactory(random)), List(new HealingPotionFactory(), new StrengthPotionFactory()), random)

  def this() = this(new Random())

  private val names: List[String] = List("Robin", "Legolas", "Sylvanas", "Artemis")

  override protected def instantiateCharacter(): GameCharacter =
    val name = names(random.nextInt(names.length))
    val hp = random.between(80, 111)
    val defense = random.between(10, 19)
    val weight = random.between(35, 51)
    new Archer(name, hp, defense, weight)