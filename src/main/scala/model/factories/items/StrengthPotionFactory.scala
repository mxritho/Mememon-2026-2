package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{Potion, StrengthPotion}

class StrengthPotionFactory extends PotionFactory:
  override def make(): Potion = new StrengthPotion()