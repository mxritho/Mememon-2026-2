package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{HealingPotion, Potion}

/**
 * Concrete factory for creating [[HealingPotion]] instances.
 */
class HealingPotionFactory extends PotionFactory:
  /**
   * Creates a new [[HealingPotion]].
   *
   * @return A new [[HealingPotion]] as a [[Potion]].
   */
  override def make(): Potion = new HealingPotion()