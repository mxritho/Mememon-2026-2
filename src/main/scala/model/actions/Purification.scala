package cl.uchile.dcc.model.actions

/**
 * Light magic spell action that curses an enemy, reducing its current HP.
 */
class Purification extends AbstractAction("Purification"):

  /**
   * Delegates casting Purification to the source unit via double dispatch.
   *
   * @param source The magic unit casting Purification.
   * @param target The target enemy.
   */
  override def doAction(source: Source, target: Target): Unit =
    source.castPurification(this, target)
