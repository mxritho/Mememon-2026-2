package cl.uchile.dcc
package model.exceptions

/**
 * Exception thrown when a required condition to perform an action is not met.
 *
 * @param message Description of the unmet requirement.
 */
class RequirementNotMetException(message: String) extends Exception(message)
