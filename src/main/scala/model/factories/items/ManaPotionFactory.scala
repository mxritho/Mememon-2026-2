package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{ManaPotion, Potion}

class ManaPotionFactory extends PotionFactory:
  override def make(): Potion = new ManaPotion()