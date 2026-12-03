package cl.uchile.dcc.model.ep4

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.*
import cl.uchile.dcc.model.entities.*
import cl.uchile.dcc.model.exceptions.{InvalidMovementException, InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.{Bow, Dagger, Staff, Wand}
import cl.uchile.dcc.model.map.BoardPanel

class RestrictionsTest extends munit.FunSuite:
  private var knight: Option[Knight] = None
  private var deadKnight: Option[Knight] = None
  private var thief: Option[Thief] = None
  private var enemy: Option[Enemy] = None
  private var blackMage: Option[BlackMage] = None
  private var whiteMage: Option[WhiteMage] = None
  private var originPanel: Option[BoardPanel] = None
  private var adjacentPanel: Option[BoardPanel] = None
  private var distantPanel: Option[BoardPanel] = None
  private var controller: Option[GameController] = None

  override def beforeEach(context: BeforeEach): Unit =
    val k = new Knight("Galahad", 117, 43, 76)
    val dk = new Knight("Dead Galahad", 0, 37, 69)
    val t = new Thief("Jesse James", 93, 28, 57)
    val e = new Enemy("Goblin", 86, 17, 13, 24)
    val bm = new BlackMage("Vivian", 109, 23, 38, 60)
    val wm = new WhiteMage("Merlin", 100, 20, 40, 60)
    val wand = new Wand("Wand", 5, 3, wm, 20)
    val staff = new Staff("Staff", 8, 5, bm, 30)
    wm.executeAction(new EquipWeapon(List(wand)), wand)
    bm.executeAction(new EquipWeapon(List(staff)), staff)

    val p0 = new BoardPanel(2, 3)
    val p1 = new BoardPanel(2, 4)
    val p2 = new BoardPanel(7, 9)
    p0.addAdjacentPanel(p1)
    p0.addUnit(k)

    val ctrl = new GameController()
    ctrl.addUnitToGame(k)

    knight = Some(k)
    deadKnight = Some(dk)
    thief = Some(t)
    enemy = Some(e)
    blackMage = Some(bm)
    whiteMage = Some(wm)
    originPanel = Some(p0)
    adjacentPanel = Some(p1)
    distantPanel = Some(p2)
    controller = Some(ctrl)

  test("A unit can only move to an adjacent panel"):
    val k = knight.get
    val moveAction = new Move(originPanel.get)
    intercept[InvalidMovementException] {
      k.executeAction(moveAction, distantPanel.get)
    }
    k.executeAction(moveAction, adjacentPanel.get)
    assert(!originPanel.get.units.contains(k))
    assert(adjacentPanel.get.units.contains(k))

  test("Invalid targets should not receive Healing or Purification"):
    val wm = whiteMage.get
    intercept[InvalidTargetException] {
      wm.executeAction(new Purification(), knight.get)
    }
    intercept[InvalidTargetException] {
      wm.executeAction(new HealingSpell(), enemy.get)
    }
    intercept[InvalidTargetException] {
      wm.executeAction(new HealingSpell(), originPanel.get)
    }
    intercept[InvalidTargetException] {
      wm.executeAction(new Purification(), originPanel.get)
    }

  test("Characters can only equip allowed weapons"):
    val t = thief.get
    val bow = new Bow("Longbow", 23, 14, t)
    val dagger = new Dagger("Bloody Dagger", 17, 9, t)
    val equipAction = new EquipWeapon(List(bow, dagger))

    intercept[RequirementNotMetException] {
      t.executeAction(equipAction, bow)
    }
    t.executeAction(equipAction, dagger)
    assertEquals(t.weaponSlot, Some(dagger))

  test("A defeated unit cannot receive spells"):
    val deadEnemy = new Enemy("Dead Goblin", 0, 16, 12, 19)
    val wm = whiteMage.get
    val bm = blackMage.get

    intercept[InvalidTargetException] {
      wm.executeAction(new HealingSpell(), deadKnight.get)
    }
    intercept[InvalidTargetException] {
      bm.executeAction(new Thunder(), deadKnight.get)
    }
    intercept[InvalidTargetException] {
      wm.executeAction(new Purification(), deadEnemy)
    }

  test("Executing an invalid action in GameController should be caught without crashing"):
    val ctrl = controller.get
    ctrl.decideNextTurn()
    ctrl.executeAction(new HealingSpell(), enemy.get)
    assert(ctrl.getCurrentUnit.isDefined)
