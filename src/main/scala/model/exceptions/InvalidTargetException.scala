package cl.uchile.dcc.model.exceptions

/**
 * Exception thrown when an action is applied to an invalid target.
 *
 * @param message Description of why the target is invalid.
 */
class InvalidTargetException(message: String) extends Exception(message)
