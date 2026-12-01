package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Wand, Weapon}

import scala.util.Random

class WandFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Oak Wand", "Crystal Wand", "Arcane Wand", "Elder Wand")

  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(6, 13)
    val weight = random.between(3, 7)
    val manaPower = random.between(20, 36)
    new Wand(name, attackPoints, weight, owner, manaPower)