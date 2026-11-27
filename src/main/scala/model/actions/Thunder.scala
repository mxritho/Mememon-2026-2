package cl.uchile.dcc.model.actions

/** Dark magic spell action that deals single-target magic damage. */
class Thunder extends AbstractAction("Thunder"):
  override def doAction(source: Source, target: Target): Unit =
    source.checkMagicRequirements(20)
    target.receiveThunder(this, source)