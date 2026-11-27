package cl.uchile.dcc.model.actions

/**
 * Base contract for all actions that a unit can perform during its turn.
 */
trait Action:
  /** The name identifying this action. */
  val name: String

  /**
   * Executes this action from a source against a target.
   *
   * @param source The unit performing the action.
   * @param target The target receiving the action.
   */
  def doAction(source: Source, target: Target): Unit
