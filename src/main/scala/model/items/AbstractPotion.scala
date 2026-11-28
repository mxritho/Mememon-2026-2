package cl.uchile.dcc.model.items

/**
 * Base abstract class for all consumable potions in the game.
 *
 * @param name The name of the potion.
 */
abstract class AbstractPotion(name: String) extends AbstractItem(name) with Potion
