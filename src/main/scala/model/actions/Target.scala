package cl.uchile.dcc.model.actions

/**
 * Contract defining an entity capable of receiving actions in the game.
 */
trait Target:
  /**
   * Receives a generic action from a source and delegates it via double dispatch.
   *
   * @param action The action being received.
   * @param source The source performing the action.
   */
  def receiveAction(action: Action, source: Source): Unit

  /**
   * Receives physical damage, mitigated by defense when applicable.
   *
   * @param damage The incoming physical attack points.
   */
  def receiveDamage(damage: Int): Unit

  /**
   * Receives direct magic damage without defense reduction.
   *
   * @param damage The incoming magic damage points.
   */
  def receiveMagicDamage(damage: Int): Unit

  /**
   * Handles an incoming physical attack action.
   *
   * @param action The attack action.
   * @param source The attacking unit.
   */
  def receiveAttack(action: Attack, source: Source): Unit

  /**
   * Handles an incoming movement action.
   *
   * @param action The move action.
   * @param source The moving unit.
   */
  def receiveMove(action: Move, source: Source): Unit

  /**
   * Handles an incoming equip weapon action.
   *
   * @param action The equip weapon action.
   * @param source The unit equipping the weapon.
   */
  def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit

  /**
   * Handles an incoming consume potion action.
   *
   * @param action The consume potion action.
   * @param source The unit consuming the potion.
   */
  def receiveConsumePotion(action: ConsumePotion, source: Source): Unit

  /**
   * Handles the effect of a Thunder spell.
   *
   * @param magicDamage The magic damage inflicted by the spell.
   */
  def receiveThunder(magicDamage: Int): Unit

  /**
   * Handles the effect of a Meteor spell.
   *
   * @param magicDamage The area magic damage inflicted by the spell.
   */
  def receiveMeteor(magicDamage: Int): Unit

  /**
   * Handles the effect of a Healing spell.
   *
   * @param magicDamage The caster's magic damage used in the healing formula.
   */
  def receiveHealing(magicDamage: Int): Unit

  /**
   * Handles the effect of a Purification spell.
   *
   * @param magicDamage The caster's magic damage used in the purification formula.
   */
  def receivePurification(magicDamage: Int): Unit
