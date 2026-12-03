package cl.uchile.dcc.model.actions

import cl.uchile.dcc.model.entities.{BlackMage, Enemy, Knight, WhiteMage}
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.items.*
import cl.uchile.dcc.model.map.BoardPanel

class SpellsTest extends munit.FunSuite:
  private var blackMage: Option[BlackMage] = None
  private var whiteMage: Option[WhiteMage] = None
  private var knight: Option[Knight] = None
  private var enemy: Option[Enemy] = None
  private var staff: Option[Staff] = None
  private var wand: Option[Wand] = None

  override def beforeEach(context: BeforeEach): Unit =
    val bm = new BlackMage("Vivi", 80, 10, 35, 100)
    val wm = new WhiteMage("Aerith", 80, 15, 35, 100)
    val k = new Knight("Arthur", 100, 20, 70)
    val e = new Enemy("Goblin", 100, 20, 10, 25)
    val s = new Staff("Dark Staff", 10, 8, bm, 40)
    val w = new Wand("Light Wand", 8, 4, wm, 20)

    bm.executeAction(new EquipWeapon(List(s)), s)
    wm.executeAction(new EquipWeapon(List(w)), w)

    blackMage = Some(bm)
    whiteMage = Some(wm)
    knight = Some(k)
    enemy = Some(e)
    staff = Some(s)
    wand = Some(w)

  test("Thunder should deal magicDamage, deduct 20 mana, and apply MagicStrengthPotion once"):
    val bm = blackMage.get
    val e = enemy.get
    val thunder = new Thunder()
    val boost = new MagicStrengthPotion()

    bm.executeAction(thunder, e)
    assertEquals(e.hp, 60)
    assertEquals(bm.manaPoints, 80)

    bm.addItem(boost)
    bm.executeAction(new ConsumePotion(List(boost)), boost)
    val secondEnemy = new Enemy("Orc", 100, 15, 10, 30)
    bm.executeAction(thunder, secondEnemy)
    assertEquals(secondEnemy.hp, 40)
    assertEquals(bm.manaPoints, 60)

    bm.executeAction(thunder, secondEnemy)
    assertEquals(secondEnemy.hp, 0)
    assertEquals(bm.manaPoints, 40)

  test("Meteor should damage all alive units on target panel and deduct 50 mana"):
    val bm = blackMage.get
    val e1 = enemy.get
    val e2 = new Enemy("Slime", 50, 10, 5, 15)
    val deadEnemy = new Enemy("Fallen", 0, 10, 5, 15)
    val panel = new BoardPanel(1, 1)
    panel.addUnit(e1)
    panel.addUnit(e2)
    panel.addUnit(deadEnemy)

    bm.executeAction(new Meteor(), panel)
    assertEquals(e1.hp, 60)
    assertEquals(e2.hp, 10)
    assertEquals(deadEnemy.hp, 0)
    assertEquals(bm.manaPoints, 50)

    intercept[InvalidTargetException] {
      bm.executeAction(new Meteor(), e1)
    }
    assertEquals(bm.manaPoints, 50)

  test("HealingSpell should heal character by 20% maxHp + magicDamage/4 and deduct 15 mana"):
    val wm = whiteMage.get
    val k = knight.get
    val e = enemy.get
    val panel = new BoardPanel(0, 0)
    val healing = new HealingSpell()

    k.receiveMagicDamage(50)
    wm.executeAction(healing, k)
    assertEquals(k.hp, 75)
    assertEquals(wm.manaPoints, 85)

    intercept[InvalidTargetException] {
      wm.executeAction(healing, e)
    }
    intercept[InvalidTargetException] {
      wm.executeAction(healing, panel)
    }
    assertEquals(wm.manaPoints, 85)

  test("Purification should damage enemy by 15% currentHp + magicDamage/2 and deduct 25 mana"):
    val wm = whiteMage.get
    val k = knight.get
    val e = enemy.get
    val panel = new BoardPanel(0, 0)
    val purification = new Purification()

    wm.executeAction(purification, e)
    assertEquals(e.hp, 75)
    assertEquals(wm.manaPoints, 75)

    intercept[InvalidTargetException] {
      wm.executeAction(purification, k)
    }
    intercept[InvalidTargetException] {
      wm.executeAction(purification, panel)
    }
    assertEquals(wm.manaPoints, 75)

  test("Mages should not cast spells of the opposite magic school"):
    val bm = blackMage.get
    val wm = whiteMage.get
    val k = knight.get
    val e = enemy.get
    val panel = new BoardPanel(0, 0)

    intercept[RequirementNotMetException] {
      bm.executeAction(new HealingSpell(), k)
    }
    intercept[RequirementNotMetException] {
      bm.executeAction(new Purification(), e)
    }

    intercept[RequirementNotMetException] {
      wm.executeAction(new Thunder(), e)
    }
    intercept[RequirementNotMetException] {
      wm.executeAction(new Meteor(), panel)
    }

    intercept[RequirementNotMetException] {
      k.executeAction(new Thunder(), e)
    }
    intercept[RequirementNotMetException] {
      k.executeAction(new HealingSpell(), k)
    }

  test("Casting spells without a magic weapon or with insufficient mana should throw RequirementNotMetException"):
    val bm = blackMage.get
    val wm = whiteMage.get
    val e = enemy.get
    val dagger = new Dagger("Iron Dagger", 12, 5, bm)
    val bow = new Bow("Short Bow", 14, 7, wm)

    bm.unequipWeapon()
    intercept[RequirementNotMetException] {
      bm.executeAction(new Thunder(), e)
    }

    bm.executeAction(new EquipWeapon(List(dagger)), dagger)
    intercept[RequirementNotMetException] {
      bm.executeAction(new Thunder(), e)
    }

    wm.executeAction(new EquipWeapon(List(bow)), bow)
    intercept[RequirementNotMetException] {
      wm.executeAction(new Purification(), e)
    }

    val lowManaMage = new BlackMage("Tired", 70, 10, 35, 10)
    val s = new Staff("Staff", 10, 8, lowManaMage, 30)
    lowManaMage.executeAction(new EquipWeapon(List(s)), s)
    intercept[RequirementNotMetException] {
      lowManaMage.executeAction(new Thunder(), e)
    }
    intercept[RequirementNotMetException] {
      lowManaMage.executeAction(new Meteor(), new BoardPanel(0, 0))
    }
