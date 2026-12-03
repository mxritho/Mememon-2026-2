package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{MagicStrengthPotion, Potion}

/**
 * Concrete factory for creating [[MagicStrengthPotion]] instances.
 */
class MagicStrengthPotionFactory extends PotionFactory:
  /**
   * Creates a new [[MagicStrengthPotion]].
   *
   * @return A new [[MagicStrengthPotion]] as a [[Potion]].
   */
  override def make(): Potion = new MagicStrengthPotion()