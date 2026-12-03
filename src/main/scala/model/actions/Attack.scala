package cl.uchile.dcc.model.actions

/**
 * Action that allows a unit to physically attack another unit.
 */
class Attack extends AbstractAction("Attack"):

  /**
   * Checks attack requirements on the source and dispatches the attack to the target.
   *
   * @param source The attacking unit.
   * @param target The target receiving the attack.
   */
  override def doAction(source: Source, target: Target): Unit =
    source.checkAttackRequirements()
    target.receiveAttack(this, source)
