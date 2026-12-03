package cl.uchile.dcc.controller

import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.entities.{Enemy, Knight}
import cl.uchile.dcc.model.exceptions.InvalidActionException
import cl.uchile.dcc.model.map.BoardPanel

class GameControllerTest extends munit.FunSuite:
  private var controller: Option[GameController] = None
  private var knight: Option[Knight] = None
  private var goblin: Option[Enemy] = None
  private var attack: Option[Attack] = None

  override def beforeEach(context: BeforeEach): Unit =
    controller = Some(new GameController())
    knight = Some(new Knight("Arthur", 100, 10, 80))
    goblin = Some(new Enemy("Goblin", 40, 25, 10, 20))
    attack = Some(new Attack())

  test("getCurrentUnit should return None at the beginning when no unit has a full action bar"):
    val ctrl = controller.get
    ctrl.addUnitToGame(knight.get)
    assertEquals(ctrl.getCurrentUnit, None)

  test("decideNextTurn should return None when no units are registered"):
    assertEquals(controller.get.decideNextTurn(), None)

  test("decideNextTurn should advance until the fastest unit is ready to take a turn"):
    val ctrl = controller.get
    ctrl.addUnitToGame(knight.get)
    ctrl.addUnitToGame(goblin.get)
    val nextUnit = ctrl.decideNextTurn()
    assert(nextUnit.isDefined)
    assertEquals(nextUnit.get.name, "Goblin")

  test("getAvailableActions should return the list of available actions for a unit"):
    val actions = controller.get.getAvailableActions(knight.get)
    assert(actions.nonEmpty)
    assert(actions.exists(_.name == "Attack"))

  test("executeAction should end the current turn after executing a valid attack"):
    val ctrl = controller.get
    val k = knight.get
    val g = goblin.get
    ctrl.addUnitToGame(k)
    ctrl.addUnitToGame(g)
    ctrl.decideNextTurn()
    assertEquals(ctrl.getCurrentUnit, Some(g))
    ctrl.executeAction(attack.get, k)
    assertEquals(k.hp, 85)
    assertEquals(ctrl.getCurrentUnit, None)

  test("executeAction should keep the current turn when an invalid action throws an exception"):
    val ctrl = controller.get
    val k = knight.get
    val g = goblin.get
    val origin = new BoardPanel(0, 0)
    val distant = new BoardPanel(4, 4)
    origin.addUnit(g)
    val failingAction = new AbstractAction("Invalid"):
      override def doAction(source: Source, target: Target): Unit =
        throw new InvalidActionException("Action is not allowed")

    ctrl.addUnitToGame(k)
    ctrl.addUnitToGame(g)

    ctrl.executeAction(attack.get, k)
    assertEquals(k.hp, 100)

    ctrl.decideNextTurn()
    assertEquals(ctrl.getCurrentUnit, Some(g))

    ctrl.executeAction(new HealingSpell(), k)
    assertEquals(ctrl.getCurrentUnit, Some(g))

    ctrl.executeAction(new Move(origin), distant)
    assertEquals(ctrl.getCurrentUnit, Some(g))

    ctrl.executeAction(attack.get, origin)
    assertEquals(ctrl.getCurrentUnit, Some(g))

    ctrl.executeAction(failingAction, k)
    assertEquals(ctrl.getCurrentUnit, Some(g))

  test("removeUnitFromGame should remove the unit from turn scheduling"):
    val ctrl = controller.get
    val g = goblin.get
    ctrl.addUnitToGame(g)
    ctrl.removeUnitFromGame(g)
    assertEquals(ctrl.decideNextTurn(), None)

  test("resetGameState should reset all action bars and clear the current turn"):
    val ctrl = controller.get
    ctrl.addUnitToGame(knight.get)
    ctrl.addUnitToGame(goblin.get)
    ctrl.decideNextTurn()
    assert(ctrl.getCurrentUnit.isDefined)
    ctrl.resetGameState()
    assertEquals(ctrl.getCurrentUnit, None)
