package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{ManaPotion, Potion}

/**
 * Concrete factory for creating [[ManaPotion]] instances.
 */
class ManaPotionFactory extends PotionFactory:
  /**
   * Creates a new [[ManaPotion]].
   *
   * @return A new [[ManaPotion]] as a [[Potion]].
   */
  override def make(): Potion = new ManaPotion()