package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.GameUnit

trait UnitFactory:
  def make(): GameUnit