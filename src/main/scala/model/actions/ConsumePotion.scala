package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.items.Potion

/**
 * Action that allows a character to consume a target potion from their inventory.
 *
 * @param usables The list of potions available to be consumed.
 */
class ConsumePotion(val usables: List[Potion] = List()) extends AbstractAction("Consume Potion"):

  /**
   * Dispatches the consume potion action to the target potion.
   *
   * @param source The unit attempting to consume the potion.
   * @param target The target potion to consume.
   */
  override def doAction(source: Source, target: Target): Unit =
    target.receiveConsumePotion(this, source)
