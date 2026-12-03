package cl.uchile.dcc.controller.state

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Action, Target}
import cl.uchile.dcc.model.entities.{GameUnit, Player}

/**
 * Terminal game state entered immediately when one team is completely defeated.
 *
 * @param defeatedTeam The player whose team has no remaining alive units.
 */
class GameOverState(val defeatedTeam: Player) extends GameState:
  /** @return True because the match has ended. */
  override def isGameOver: Boolean = true

  /** @return A game-over message identifying the defeated team. */
  override def statusMessage: String = s"Game Over! ${defeatedTeam.name} has been defeated."

  /**
   * Stops turn progression once the game has ended.
   *
   * @param controller The game controller.
   * @return Always None because no further turns can be taken.
   */
  override def decideNextTurn(controller: GameController): Option[GameUnit] = None

  /**
   * Rejects further action execution and delivers the game-over message.
   *
   * @param controller The game controller.
   * @param action     The attempted action.
   * @param target     The attempted target.
   * @return The game-over message.
   */
  override def executeAction(controller: GameController, action: Action, target: Target): String =
    println(statusMessage)
    statusMessage

  /**
   * Replaces the standard action completion message with the game-over message.
   *
   * @param actionMessage The standard action message (ignored once the game ends).
   * @return The game-over message.
   */
  override def onActionCompleted(actionMessage: String): String = statusMessage