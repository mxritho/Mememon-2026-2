package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.entities.Knight
import cl.uchile.dcc.model.exceptions.{InvalidMovementException, InvalidTargetException}
import cl.uchile.dcc.model.items.{HealingPotion, Sword}
import cl.uchile.dcc.model.map.BoardPanel

class ActionAndPanelTest extends munit.FunSuite:

  test("Actions should have correct names and string representations"):
    val origin = new BoardPanel(0, 0)
    assertEquals(new Attack().name, "Attack")
    assertEquals(new Move(origin).name, "Move")
    assertEquals(new EquipWeapon().name, "Equip Weapon")
    assertEquals(new ConsumePotion().name, "Consume Potion")
    assertEquals(new Thunder().name, "Thunder")
    assertEquals(new Meteor().name, "Meteor")
    assertEquals(new HealingSpell().name, "Healing")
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
    val sword = new Sword("Excalibur", 30, 10, knight)
    knight.executeAction(new EquipWeapon(List(sword)), sword)

    intercept[InvalidTargetException] {
      panel.receiveAction(new Attack(), knight)
    }
    intercept[InvalidTargetException] {
      knight.executeAction(new EquipWeapon(), panel)
    }
    intercept[InvalidTargetException] {
      knight.executeAction(new ConsumePotion(List(new HealingPotion())), panel)
    }
    intercept[InvalidTargetException] {
      panel.receiveDamage(10)
    }
    intercept[InvalidTargetException] {
      panel.receiveMagicDamage(10)
    }
    intercept[InvalidTargetException] {
      panel.receiveThunder(10)
    }
    intercept[InvalidTargetException] {
      panel.receiveHealing(10)
    }
    intercept[InvalidTargetException] {
      panel.receivePurification(10)
    }
