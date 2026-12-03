package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{ConsumePotion, Source}

/**
 * A magic potion that increases the magic damage of the next spell by 50%.
 *
 * @param name The name of the potion.
 */
class MagicStrengthPotion(name: String = "Magic Strength Potion") extends AbstractPotion(name):

  /**
   * Dispatches magic strength potion consumption back to the source.
   *
   * @param action The consume potion action.
   * @param source The unit consuming this potion.
   */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    source.consumeMagicStrengthPotion(this)
