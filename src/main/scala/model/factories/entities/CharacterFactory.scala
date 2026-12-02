package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.GameCharacter

trait CharacterFactory extends UnitFactory:
  override def make(): GameCharacter