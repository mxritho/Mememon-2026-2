package cl.uchile.dcc.model.factories.items

import cl.uchile.dcc.model.items.Potion

trait PotionFactory:
  def make(): Potion