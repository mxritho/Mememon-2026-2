package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.Target

/**
 * Base contract for all usable items (weapons and potions) in the game.
 */
trait Item extends Target:
  /** The name of the item. */
  val name: String
