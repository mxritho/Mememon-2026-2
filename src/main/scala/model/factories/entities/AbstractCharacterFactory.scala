package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.actions.EquipWeapon
import cl.uchile.dcc.model.entities.GameCharacter
import cl.uchile.dcc.model.factories.items.{PotionFactory, WeaponFactory}

import scala.util.Random

/**
 * Base abstract factory for playable characters.
 * Acts as a client of [[WeaponFactory]] and [[PotionFactory]] to equip each newly created
 * character with a compatible weapon and initial potions without coupling to concrete item classes.
 *
 * @param weaponFactories     Factories of compatible weapons that can be equipped by the character.
 * @param potionFactories     Factories of potions that can be added to the character's inventory.
 * @param random              The random number generator used for stats and resource selection.
 * @param initialPotionsCount The number of starting potions added to each created character's inventory.
 */
abstract class AbstractCharacterFactory(private val weaponFactories: List[WeaponFactory],
                                        private val potionFactories: List[PotionFactory],
                                        protected val random: Random = new Random(), private val initialPotionsCount: Int = 2)
  extends CharacterFactory:

  /**
   * Instantiates the concrete playable character with randomized base attributes.
   *
   * @return The newly created [[GameCharacter]] before equipping initial resources.
   */
  protected def instantiateCharacter(): GameCharacter

  /**
   * Creates a playable character, equips it with a weapon from the provided weapon factories,
   * and populates its inventory using the provided potion factories.
   *
   * @return A fully initialized [[GameCharacter]].
   */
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