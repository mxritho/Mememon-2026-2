package cl.uchile.dcc
package model.exceptions

/**
 * Exception thrown when a unit attempts an invalid movement on the map.
 *
 * @param message Description of why the movement is invalid.
 */
class InvalidMovementException(message: String) extends Exception(message)
