package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Bow, Weapon}

import scala.util.Random

class BowFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Short Bow", "Long Bow", "Composite Bow", "Hunter Bow")

  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(15, 29)
    val weight = random.between(6, 13)
    new Bow(name, attackPoints, weight, owner)