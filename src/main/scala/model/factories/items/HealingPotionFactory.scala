package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{HealingPotion, Potion}

class HealingPotionFactory extends PotionFactory:
  override def make(): Potion = new HealingPotion()