package cl.uchile.dcc.turnscheduler

import cl.uchile.dcc.model.entities.GameUnit

/**
 * Manages the turn order of combat units using an action bar system
 * based on each unit's weight and equipped weapon weight.
 */
class TurnScheduler:
  private var unitProgress: Map[GameUnit, Double] = Map()

  /**
   * Adds a new unit to the turn scheduler with an initial action bar progress of 0.0.
   *
   * @param unit The combat unit to register.
   */
  def addUnit(unit: GameUnit): Unit =
    if (!unitProgress.contains(unit))
      unitProgress += (unit -> 0.0)

  /**
   * Removes a unit from the turn scheduler.
   *
   * @param unit The combat unit to remove.
   */
  def removeUnit(unit: GameUnit): Unit =
    unitProgress -= unit

  /**
   * Calculates the maximum action bar capacity for all registered units.
   *
   * @return A map associating each unit with its maximum action bar value.
   */
  def calculateMaxActionBar(): Map[GameUnit, Double] =
    unitProgress.keys.map(unit => unit -> unit.actionBar).toMap

  /**
   * Resets the action bar progress of a specific unit to zero.
   *
   * @param unit The unit whose action bar will be reset.
   */
  def resetActionBar(unit: GameUnit): Unit =
    if (unitProgress.contains(unit))
      unitProgress = unitProgress.updated(unit, 0.0)

  /**
   * Increases the action bar progress of all registered units by a fixed amount.
   *
   * @param k The amount to add to every unit's action bar.
   */
  def increaseAllActionBars(k: Double): Unit =
    unitProgress = unitProgress.map { case (unit, currentBar) =>
      unit -> (currentBar + k)
    }

  /**
   * Checks whether a specific unit has filled its action bar.
   *
   * @param unit The unit to check.
   * @return True if the unit's current progress is at least its maximum action bar, false otherwise.
   */
  def isActionBarCompleted(unit: GameUnit): Boolean =
    unitProgress.get(unit).exists(_ >= unit.actionBar)

  /**
   * Retrieves all units that have completed their action bar, ordered from highest to lowest surplus.
   *
   * @return A sorted list of ready units.
   */
  def readyInOrder(): List[GameUnit] =
    unitProgress.keys
      .filter(isActionBarCompleted)
      .toList
      .sortBy(unit => unitProgress(unit) - unit.actionBar)(using Ordering[Double].reverse)

  /**
   * Gets the single unit with highest priority to take the current turn.
   *
   * @return Some(unit) if at least one unit is ready, or None otherwise.
   */
  def getTurn(): Option[GameUnit] =
    readyInOrder().headOption
