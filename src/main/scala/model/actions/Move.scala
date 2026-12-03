package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.map.Panel

/**
 * Action that allows a unit to move from its current panel to an adjacent panel.
 *
 * @param currentPanel The panel where the unit is currently located.
 */
class Move(val currentPanel: Panel) extends AbstractAction("Move"):

  /**
   * Dispatches the movement action to the destination target.
   *
   * @param source The unit attempting to move.
   * @param target The target panel to move to.
   */
  override def doAction(source: Source, target: Target): Unit =
    target.receiveMove(this, source)
