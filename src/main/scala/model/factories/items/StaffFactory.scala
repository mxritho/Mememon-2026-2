package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.items.{Staff, Weapon}

import scala.util.Random

class StaffFactory(private val random: Random = new Random()) extends WeaponFactory:
  private val names: List[String] = List("Wizard Staff", "Astral Staff", "Sage Staff", "Dragon Staff")

  override def make(owner: GameCharacter): Weapon =
    val name = names(random.nextInt(names.length))
    val attackPoints = random.between(10, 19)
    val weight = random.between(7, 13)
    val manaPower = random.between(30, 51)
    new Staff(name, attackPoints, weight, owner, manaPower)