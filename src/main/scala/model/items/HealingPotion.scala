package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{ConsumePotion, Source}

/**
 * A common potion that restores 20% of the consumer's maximum health points.
 *
 * @param name The name of the potion.
 */
class HealingPotion(name: String = "Healing Potion") extends AbstractPotion(name):

  /**
   * Dispatches healing potion consumption back to the source.
   *
   * @param action The consume potion action.
   * @param source The unit consuming this potion.
   */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    source.consumeHealingPotion(this)
