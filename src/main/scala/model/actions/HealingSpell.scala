package cl.uchile.dcc.model.actions

/**
 * Light magic spell action that heals a target character.
 */
class HealingSpell extends AbstractAction("Healing"):

  /**
   * Delegates casting Healing to the source unit via double dispatch.
   *
   * @param source The magic unit casting Healing.
   * @param target The target character.
   */
  override def doAction(source: Source, target: Target): Unit =
    source.castHealing(this, target)
