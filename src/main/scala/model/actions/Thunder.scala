package cl.uchile.dcc.model.actions

/**
 * Dark magic spell action that deals single-target magic damage.
 */
class Thunder extends AbstractAction("Thunder"):

  /**
   * Delegates casting Thunder to the source unit via double dispatch.
   *
   * @param source The magic unit casting Thunder.
   * @param target The target unit.
   */
  override def doAction(source: Source, target: Target): Unit =
    source.castThunder(this, target)
