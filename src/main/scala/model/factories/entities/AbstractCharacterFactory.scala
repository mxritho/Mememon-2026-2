package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.actions.EquipWeapon
import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.factories.items.{PotionFactory, WeaponFactory}

import scala.util.Random

abstract class AbstractCharacterFactory(private val weaponFactories: List[WeaponFactory],
                                        private val potionFactories: List[PotionFactory],
                                        protected val random: Random = new Random(), private val initialPotionsCount: Int = 2)
  extends CharacterFactory:

  protected def instantiateCharacter(): GameCharacter

  override def make(): GameCharacter =
    val character = instantiateCharacter()
    if (weaponFactories.nonEmpty)
      val weaponFactory = weaponFactories(random.nextInt(weaponFactories.length))
      val weapon = weaponFactory.make(character)
      character.executeAction(new EquipWeapon(List(weapon)), weapon)
    if (potionFactories.nonEmpty)
      for _ <- 0 until math.max(0, initialPotionsCount) do
        val potionFactory = potionFactories(random.nextInt(potionFactories.length))
        character.addItem(potionFactory.make())
    character