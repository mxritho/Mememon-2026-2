package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.{MagicStrengthPotion, Potion}

class MagicStrengthPotionFactory extends PotionFactory:
  override def make(): Potion = new MagicStrengthPotion()