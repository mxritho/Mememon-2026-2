package cl.uchile.dcc
package model.exceptions

/**
 * Exception thrown when an invalid action is attempted.
 *
 * @param message Description of the invalid action.
 */
class InvalidActionException(message: String) extends Exception(message)
