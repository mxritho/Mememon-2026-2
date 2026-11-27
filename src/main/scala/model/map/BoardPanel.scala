package cl.uchile.dcc.model.map

import cl.uchile.dcc.model.actions.{Action, Attack, ConsumePotion, EquipWeapon, Healing, Meteor, Move, Purification, Source, Thunder}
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

  override def units: List[GameUnit] = _units
  override def adjacentPanels: List[Panel] = _adjacentPanels

  override def addUnit(unit: GameUnit): Unit =
    if (!_units.contains(unit)) _units = unit :: _units

  override def removeUnit(unit: GameUnit): Unit =
    _units = _units.filterNot(_ == unit)

  override def addAdjacentPanel(panel: Panel): Unit =
    if (!_adjacentPanels.contains(panel)) _adjacentPanels = panel :: _adjacentPanels

  override def receiveAction(action: Action, source: Source): Unit =
    action.doAction(source, this)

  override def receiveMove(action: Move, source: Source): Unit =
    if (!action.currentPanel.adjacentPanels.contains(this))
      throw new InvalidMovementException(s"Cannot move to panel ($x, $y) because it is not adjacent")
    source.executeMove(this, action.currentPanel)

  override def receiveDamage(damage: Int): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive damage")

  override def receiveAttack(action: Attack, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot be attacked")

  override def receiveEquipWeapon(action: EquipWeapon, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot be equipped")

  override def receiveConsumePotion(action: ConsumePotion, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot be consumed")

  override def receiveThunder(action: Thunder, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive Thunder")

  override def receiveMeteor(action: Meteor, source: Source): Unit = {}

  override def receiveHealing(action: Healing, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive Healing")

  override def receivePurification(action: Purification, source: Source): Unit =
    throw new InvalidTargetException(s"Panel ($x, $y) cannot receive Purification")

  override def toString: String = s"BoardPanel($x, $y)"