package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Sword, Weapon}

import scala.util.Random

class SwordFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Iron Sword", "Steel Sword", "Excalibur", "Broadsword")

  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(20, 36)
    val weight = random.between(8, 16)
    new Sword(name, attackPoints, weight, owner)