package cl.uchile.dcc.model.factories

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.model.actions.{Attack, ConsumePotion}
import cl.uchile.dcc.model.entities.{Enemy, Knight, MagicGameCharacter}
import cl.uchile.dcc.model.exceptions.InvalidActionException
import cl.uchile.dcc.model.factories.entities.*
import cl.uchile.dcc.model.factories.items.*
import cl.uchile.dcc.model.items.MagicWeapon

import scala.util.Random

class FactoriesAndInitTest extends munit.FunSuite:
  test("Weapon factories should create valid randomized weapons assigned to their owner"):
    val owner = new Knight("Arthur", 100, 15, 50)
    val seeded = new Random(42)

    val sword = new SwordFactory(seeded).make(owner)
    val dagger = new DaggerFactory(seeded).make(owner)
    val bow = new BowFactory(seeded).make(owner)
    val wand = new WandFactory(seeded).make(owner)
    val staff = new StaffFactory(seeded).make(owner)

    assert(new SwordFactory().make(owner).attackPoints >= 20)
    assert(new DaggerFactory().make(owner).attackPoints >= 12)
    assert(new BowFactory().make(owner).attackPoints >= 15)
    assert(new WandFactory().make(owner).magicAttackForSpell >= 20)
    assert(new StaffFactory().make(owner).magicAttackForSpell >= 30)

    assertEquals(sword.owner, owner)
    assert(sword.attackPoints >= 20 && sword.attackPoints <= 35)
    assert(sword.weight >= 8 && sword.weight <= 15)

    assertEquals(dagger.owner, owner)
    assert(dagger.attackPoints >= 12 && dagger.attackPoints <= 22)
    assert(dagger.weight >= 3 && dagger.weight <= 7)

    assertEquals(bow.owner, owner)
    assert(bow.attackPoints >= 15 && bow.attackPoints <= 28)
    assert(bow.weight >= 6 && bow.weight <= 12)

    assert(wand.isInstanceOf[MagicWeapon])
    assert(wand.magicAttackForSpell >= 20 && wand.magicAttackForSpell <= 35)

    assert(staff.isInstanceOf[MagicWeapon])
    assert(staff.magicAttackForSpell >= 30 && staff.magicAttackForSpell <= 50)

  test("Potion factories should create all four consumable potion types"):
    val healing = new HealingPotionFactory().make()
    val strength = new StrengthPotionFactory().make()
    val mana = new ManaPotionFactory().make()
    val magicStrength = new MagicStrengthPotionFactory().make()

    assertEquals(healing.name, "Healing Potion")
    assertEquals(strength.name, "Strength Potion")
    assertEquals(mana.name, "Mana Potion")
    assertEquals(magicStrength.name, "Magic Strength Potion")

    val knight = new Knight("Arthur", 100, 20, 50)
    knight.addItem(strength)
    knight.executeAction(new ConsumePotion(List(strength)), strength)
    assertEquals(knight.defense, 23)

  test("Character and enemy factories should instantiate valid units with compatible starting resources"):
    val seeded = new Random(123)
    val knight = new KnightFactory(seeded).make()
    val archer = new ArcherFactory(seeded).make()
    val thief = new ThiefFactory(seeded).make()
    val blackMage = new BlackMageFactory(seeded).make()
    val whiteMage = new WhiteMageFactory(seeded).make()
    val enemy = new EnemyFactory(seeded).make()

    assert(new KnightFactory().make().weaponSlot.isDefined)
    assert(new ArcherFactory().make().weaponSlot.isDefined)
    assert(new ThiefFactory().make().weaponSlot.isDefined)
    assert(new BlackMageFactory().make().weaponSlot.isDefined)
    assert(new WhiteMageFactory().make().weaponSlot.isDefined)
    assert(new EnemyFactory().make().hp >= 50)

    val characters = List(knight, archer, thief, blackMage, whiteMage)
    characters.foreach { char =>
      assert(char.hp > 0)
      assert(char.defense > 0)
      assert(char.weight > 0)
      assert(char.weaponSlot.isDefined)
      assertEquals(char.inventory.size, 2)
    }

    assert(blackMage.isInstanceOf[MagicGameCharacter])
    assert(whiteMage.isInstanceOf[MagicGameCharacter])
    assert(blackMage.asInstanceOf[MagicGameCharacter].manaPoints >= 100)
    assert(whiteMage.asInstanceOf[MagicGameCharacter].manaPoints >= 120)
    assert(blackMage.weaponSlot.get.magicAttackForSpell >= 20)
    assert(whiteMage.weaponSlot.get.magicAttackForSpell >= 20)

    assert(enemy.isInstanceOf[Enemy])
    assert(enemy.hp >= 50 && enemy.hp <= 100)

  test("Character factories should handle custom empty weapon or potion factory lists gracefully"):
    val bareKnight = new KnightFactory(List(), List(), new Random(7), initialPotionsCount = 0).make()
    assertEquals(bareKnight.weaponSlot, None)
    assert(bareKnight.inventory.isEmpty)

  test("GameController.initializeGame should randomly create two teams, resources, and a linked board"):
    val controller = new GameController()
    controller.initializeGame(teamSize = 3, gridWidth = 3, gridHeight = 3, random = new Random(99))

    assertEquals(controller.players.size, 2)
    assertEquals(controller.players.head.name, "Player 1")
    assertEquals(controller.players(1).name, "Player 2")
    assertEquals(controller.players.head.units.size, 3)
    assertEquals(controller.players(1).units.size, 3)
    assert(controller.players.forall(_.isAlive))
    assert(!controller.isGameOver)

    assertEquals(controller.board.size, 9)
    val corner = controller.board.find(p => p.x == 0 && p.y == 0).get
    val center = controller.board.find(p => p.x == 1 && p.y == 1).get
    assertEquals(corner.adjacentPanels.size, 2)
    assertEquals(center.adjacentPanels.size, 4)

    val placedUnits = controller.board.flatMap(_.units)
    assertEquals(placedUnits.size, 6)
    assertEquals(controller.getCurrentUnit, None)
    assert(controller.decideNextTurn().isDefined)

  test("GameController.initializeGameWithFactories should reject invalid parameters and support re-initialization"):
    val controller = new GameController()
    val heroFactories: List[UnitFactory] = List(new KnightFactory(new Random(1)))
    val enemyFactories: List[UnitFactory] = List(new EnemyFactory(new Random(2)))

    intercept[InvalidActionException] {
      controller.initializeGameWithFactories(List(), enemyFactories, 2)
    }
    intercept[InvalidActionException] {
      controller.initializeGameWithFactories(heroFactories, List(), 2)
    }
    intercept[InvalidActionException] {
      controller.initializeGameWithFactories(heroFactories, enemyFactories, teamSize = 0)
    }
    intercept[InvalidActionException] {
      controller.initializeGameWithFactories(heroFactories, enemyFactories, teamSize = 1, gridWidth = 0)
    }
    intercept[InvalidActionException] {
      controller.initializeGameWithFactories(heroFactories, enemyFactories, teamSize = 1, gridHeight = 0)
    }

    val weakEnemyFactory = new UnitFactory:
      override def make(): Enemy = new Enemy("Weakling", 1, 5, 0, 100)

    controller.initializeGameWithFactories(heroFactories, List(weakEnemyFactory), teamSize = 1, random = new Random(5))
    val attacker = controller.decideNextTurn().get
    val target = controller.players(1).units.head
    assertEquals(attacker, controller.players.head.units.head)

    val endMsg = controller.executeAction(new Attack(), target)
    assert(controller.isGameOver)
    assertEquals(endMsg, "Game Over! Player 2 has been defeated.")

    controller.initializeGame(teamSize = 2, gridWidth = 2, gridHeight = 2, random = new Random(10))
    assert(!controller.isGameOver)
    assertEquals(controller.players.size, 2)
    assertEquals(controller.board.size, 4)
