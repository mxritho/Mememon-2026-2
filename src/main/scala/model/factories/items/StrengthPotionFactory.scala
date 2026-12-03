package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{Potion, StrengthPotion}

/**
 * Concrete factory for creating [[StrengthPotion]] instances.
 */
class StrengthPotionFactory extends PotionFactory:
  /**
   * Creates a new [[StrengthPotion]].
   *
   * @return A new [[StrengthPotion]] as a [[Potion]].
   */
  override def make(): Potion = new StrengthPotion()