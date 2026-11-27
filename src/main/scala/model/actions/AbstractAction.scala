package cl.uchile.dcc.model.actions

/**
 * Base abstract class for actions, providing common name storage and string representation.
 *
 * @param name The name of the action.
 */
abstract class AbstractAction(override val name: String) extends Action:

  /** @return The name of the action as its string representation. */
  override def toString: String = name
