package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.entities.Knight
import cl.uchile.dcc.model.exceptions.{InvalidMovementException, InvalidTargetException}
import cl.uchile.dcc.model.map.BoardPanel

class ActionAndPanelTest extends munit.FunSuite:
  test("Actions should have correct names and string representations"):
    val origin = new BoardPanel(0, 0)
    assertEquals(new Attack().name, "Attack")
    assertEquals(new Move(origin).name, "Move")
    assertEquals(new ConsumePotion(List()).name, "Consume Potion")
    assertEquals(new Thunder().name, "Thunder")
    assertEquals(new Meteor().name, "Meteor")
    assertEquals(new Healing().name, "Healing")
    assertEquals(new Purification().name, "Purification")
    assertEquals(new Attack().toString, "Attack")

  test("BoardPanel should store coordinates, units, and adjacent panels without duplicates"):
    val panel = new BoardPanel(1, 2)
    val adjacent = new BoardPanel(1, 3)
    val knight = new Knight("Arthur", 100, 15, 50)
    assertEquals(panel.x, 1)
    assertEquals(panel.y, 2)
    assertEquals(panel.toString, "BoardPanel(1, 2)")
    assert(panel.units.isEmpty)
    assert(panel.adjacentPanels.isEmpty)

    panel.addUnit(knight)
    panel.addUnit(knight)
    assertEquals(panel.units.size, 1)

    panel.addAdjacentPanel(adjacent)
    panel.addAdjacentPanel(adjacent)
    assertEquals(panel.adjacentPanels.size, 1)

    panel.removeUnit(knight)
    assert(panel.units.isEmpty)

  test("A unit should move to an adjacent panel and fail on a non-adjacent panel"):
    val origin = new BoardPanel(0, 0)
    val adjacent = new BoardPanel(0, 1)
    val distant = new BoardPanel(5, 5)
    val knight = new Knight("Arthur", 100, 15, 50)

    origin.addAdjacentPanel(adjacent)
    origin.addUnit(knight)
    val move = new Move(origin)

    intercept[InvalidMovementException] {
      knight.executeAction(move, distant)
    }
    knight.executeAction(move, adjacent)
    assert(!origin.units.contains(knight))
    assert(adjacent.units.contains(knight))

  test("BoardPanel should reject non-applicable actions with InvalidTargetException"):
    val panel = new BoardPanel(0, 0)
    val knight = new Knight("Arthur", 100, 15, 50)
    intercept[InvalidTargetException] {
      panel.receiveDamage(10)
    }
    intercept[InvalidTargetException] {
      panel.receiveAttack(new Attack(), knight)
    }
    intercept[InvalidTargetException] {
      panel.receiveHealing(new Healing(), knight)
    }
    intercept[InvalidTargetException] {
      panel.receivePurification(new Purification(), knight)
    }