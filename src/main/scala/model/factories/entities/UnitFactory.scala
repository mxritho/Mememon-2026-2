package cl.uchile.dcc.model.factories.entities

import cl.uchile.dcc.model.entities.GameUnit

/**
 * Factory Method contract for creating combat units (playable characters or enemies).
 */
trait UnitFactory:
  /**
   * Creates a new combat unit ready to participate in a match.
   *
   * @return A newly instantiated [[GameUnit]].
   */
  def make(): GameUnit