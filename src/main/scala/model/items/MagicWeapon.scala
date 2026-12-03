package cl.uchile.dcc.model.items

/**
 * Contract for magical weapons that provide magic attack power for casting spells.
 */
trait MagicWeapon extends Weapon:
  /** The magic attack power of the weapon. */
  val manaPower: Int
