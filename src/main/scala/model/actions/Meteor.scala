package cl.uchile.dcc.model.actions

/**
 * Dark magic spell action that deals area-of-effect magic damage to all units on a panel.
 */
class Meteor extends AbstractAction("Meteor"):

  /**
   * Delegates casting Meteor to the source unit via double dispatch.
   *
   * @param source The magic unit casting Meteor.
   * @param target The target panel.
   */
  override def doAction(source: Source, target: Target): Unit =
    source.castMeteor(this, target)
