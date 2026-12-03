package cl.uchile.dcc.model.map

import cl.uchile.dcc.model.actions.Target
import cl.uchile.dcc.model.entities.GameUnit

/**
 * Contract representing a single tile (panel) on the game map.
 */
trait Panel extends Target:
  /** The horizontal coordinate of the panel. */
  val x: Int

  /** The vertical coordinate of the panel. */
  val y: Int

  /** @return A list of all units currently positioned on this panel. */
  def units: List[GameUnit]

  /** @return A list of all panels directly adjacent to this one. */
  def adjacentPanels: List[Panel]

  /**
   * Adds a unit to this panel if it is not already present.
   *
   * @param unit The unit to place on the panel.
   */
  def addUnit(unit: GameUnit): Unit

  /**
   * Removes a unit from this panel.
   *
   * @param unit The unit to remove from the panel.
   */
  def removeUnit(unit: GameUnit): Unit

  /**
   * Registers another panel as adjacent to this panel.
   *
   * @param panel The adjacent panel to link.
   */
  def addAdjacentPanel(panel: Panel): Unit
