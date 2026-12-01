package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Dagger, Weapon}

import scala.util.Random

class DaggerFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Iron Dagger", "Shadow Dagger", "Quick Blade", "Silver Dirk")

  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(12, 23)
    val weight = random.between(3, 8)
    new Dagger(name, attackPoints, weight, owner)