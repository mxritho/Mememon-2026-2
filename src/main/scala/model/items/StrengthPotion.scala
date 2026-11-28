package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{ConsumePotion, Source}

/**
 * A common potion that increases the consumer's defense by 15%.
 *
 * @param name The name of the potion.
 */
class StrengthPotion(name: String = "Strength Potion") extends AbstractPotion(name):

  /**
   * Dispatches strength potion consumption back to the source.
   *
   * @param action The consume potion action.
   * @param source The unit consuming this potion.
   */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    source.consumeStrengthPotion(this)
