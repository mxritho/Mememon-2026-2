package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{ConsumePotion, Source}

/**
 * A magic potion that restores 30% of the consumer's maximum mana points.
 *
 * @param name The name of the potion.
 */
class ManaPotion(name: String = "Mana Potion") extends AbstractPotion(name):

  /**
   * Dispatches mana potion consumption back to the source.
   *
   * @param action The consume potion action.
   * @param source The unit consuming this potion.
   */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    source.consumeManaPotion(this)
