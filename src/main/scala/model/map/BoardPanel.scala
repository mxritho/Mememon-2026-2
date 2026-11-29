package cl.uchile.dcc.model.map

import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.entities.GameUnit
import cl.uchile.dcc.model.exceptions.{InvalidMovementException, InvalidTargetException}

/**
 * Represents a concrete grid tile (panel) on the game map where units can be positioned.
 *
 * @param x The horizontal coordinate of the panel.
 * @param y The vertical coordinate of the panel.
 */
class BoardPanel(override val x: Int, override val y: Int) extends Panel:
  private var _units: List[GameUnit] = List()
  private var _adjacentPanels: List[Panel] = List()

  /** @return A list of all units currently located on this panel. */
  override def units: List[GameUnit] = _units

  /** @return A list of all panels directly adjacent to this one. */
  override def adjacentPanels: List[Panel] = _adjacentPanels

  /**
   * Adds a unit to this panel if it is not already present.
   *
   * @param unit The unit to add.
   */
  override def addUnit(unit: GameUnit): Unit =
    if (!_units.contains(unit)) _units = unit :: _units

  /**
   * Removes a unit from this panel.
   *
   * @param unit The unit to remove.
   */
  override def removeUnit(unit: GameUnit): Unit =
    _units = _units.filterNot(_ == unit)

  /**
   * Links another panel as adjacent to this one.
   *
   * @param panel The adjacent panel to add.
   */
  override def addAdjacentPanel(panel: Panel): Unit =
    if (!_adjacentPanels.contains(panel)) _adjacentPanels = panel :: _adjacentPanels

  /**
   * Delegates the incoming action back to the action using double dispatch.
   *
   * @param action The action being received.
   * @param source The source performing the action.
   */
  override def receiveAction(action: Action, source: Source): Unit =
    action.doAction(source, this)

  /**
   * Moves a source unit from its current panel to this panel if they are adjacent.
   *
   * @param action The move action containing the origin panel.
   * @param source The unit attempting to move.
   */
  override def receiveMove(action: Move, source: Source): Unit =
    if (!action.currentPanel.adjacentPanels.contains(this))
      throw new InvalidMovementException(s"Cannot move to panel ($x, $y) because it is not adjacent")
    source.executeMove(this, action.currentPanel)

  /**
   * Applies Meteor area damage to all alive units located on this panel.
   *
   * @param magicDamage The magic damage dealt to each alive unit on this panel.
   */
  override def receiveMeteor(magicDamage: Int): Unit =
    _units.filter(_.hp > 0).foreach(_.receiveMagicDamage(magicDamage))

  /** Rejects physical damage because a panel cannot be damaged. */
  override def receiveDamage(damage: Int): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive damage")

  /** Rejects magic damage directly because a panel cannot take direct unit damage. */
  override def receiveMagicDamage(damage: Int): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive magic damage")

  /** Rejects physical attacks against a panel. */
  override def receiveAttack(action: Attack, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot be attacked")

  /** Rejects weapon equipping against a panel. */
  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot be equipped")

  /** Rejects potion consumption against a panel. */
  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot be consumed")

  /** Rejects Thunder spell against a panel. */
  override def receiveThunder(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive Thunder")

  /** Rejects Healing spell against a panel. */
  override def receiveHealing(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive Healing")

  /** Rejects Purification spell against a panel. */
  override def receivePurification(magicDamage: Int): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive Purification")

  /** @return A readable string representation of the panel coordinates. */
  override def toString: String = s"BoardPanel($x, $y)"
