package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.Potion

/**
 * Factory Method contract for creating consumable potions.
 */
trait PotionFactory:
  /**
   * Creates a new consumable potion.
   *
   * @return A newly instantiated [[Potion]].
   */
  def make(): Potion