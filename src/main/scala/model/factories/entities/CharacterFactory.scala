package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.GameCharacter

/**
 * Factory Method contract for creating playable characters equipped with starting resources.
 */
trait CharacterFactory extends UnitFactory:
  /**
   * Creates a new playable character equipped with a compatible weapon and starting potions.
   *
   * @return A newly instantiated [[GameCharacter]].
   */
  override def make(): GameCharacter