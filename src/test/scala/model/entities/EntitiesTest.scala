package cl.uchile.dcc.model.entities

import cl.uchile.dcc.model.actions.{Attack, ConsumePotion, EquipWeapon}
import cl.uchile.dcc.model.exceptions.RequirementNotMetException
import cl.uchile.dcc.model.items.*

class EntitiesTest extends munit.FunSuite:
  test("Common characters should initialize correctly with their base attributes"):
    val knight = new Knight("Arthur", 100, 15, 50)
    val archer = new Archer("Robin", 85, 12, 40)
    val thief = new Thief("Theo", 70, 20, 35)

    assertEquals(knight.name, "Arthur")
    assertEquals(knight.hp, 100)
    assertEquals(knight.maxHp, 100)
    assertEquals(knight.defense, 15)
    assertEquals(knight.weight, 50)
    assertEquals(knight.weaponSlot, None)
    assert(knight.inventory.isEmpty)
    assertEquals(archer.name, "Robin")
    assertEquals(thief.name, "Theo")
    assertEquals(knight.toString, "Arthur(HP: 100/100)")

  test("Magic characters should initialize correctly with their base attributes and mana"):
    val whiteMage = new WhiteMage("Gandalf", 65, 20, 35, 200)
    val blackMage = new BlackMage("Voldemort", 60, 15, 30, 150)

    assertEquals(whiteMage.name, "Gandalf")
    assertEquals(whiteMage.hp, 65)
    assertEquals(whiteMage.manaPoints, 200)
    assertEquals(whiteMage.maxMana, 200)
    assertEquals(whiteMage.toString, "Gandalf(HP: 65/65, MP: 200/200)")
    assertEquals(blackMage.name, "Voldemort")
    assertEquals(blackMage.manaPoints, 150)

  test("A Player should hold a list of units and report alive or defeated accurately"):
    val knight = new Knight("Artorias", 100, 15, 50)
    val deadKnight = new Knight("Fallen", 0, 10, 50)
    val alivePlayer = new Player(List(knight))
    val defeatedPlayer = new Player(List(deadKnight))

    assertEquals(alivePlayer.units.length, 1)
    assert(alivePlayer.isAlive)
    assert(!defeatedPlayer.isAlive)
    assert(alivePlayer.toString.contains("alive: true"))

  test("An Enemy should initialize correctly with its base attributes"):
    val enemy = new Enemy("Goblin", 40, 20, 10, 20)
    assertEquals(enemy.name, "Goblin")
    assertEquals(enemy.hp, 40)
    assertEquals(enemy.attack, 20)
    assertEquals(enemy.defense, 10)
    assertEquals(enemy.weight, 20)
    assertEquals(enemy.actionBar, 20.0)
    assert(enemy.findAction("Attack").isDefined)
    assertEquals(enemy.findAction("Unknown"), None)

  test("An Enemy should reject equipping any weapon"):
    val enemy = new Enemy("Goblin", 40, 20, 10, 20)
    val knight = new Knight("Arthur", 100, 15, 50)
    val sword = new Sword("Iron Sword", 15, 10, knight)
    val dagger = new Dagger("Iron Dagger", 10, 5, knight)
    val bow = new Bow("Short Bow", 12, 7, knight)
    val wand = new Wand("Wand", 5, 3, knight, 20)
    val staff = new Staff("Staff", 8, 6, knight, 30)

    intercept[RequirementNotMetException] {
      enemy.executeAction(new EquipWeapon(List(sword)), sword)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new EquipWeapon(List(dagger)), dagger)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new EquipWeapon(List(bow)), bow)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new EquipWeapon(List(wand)), wand)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new EquipWeapon(List(staff)), staff)
    }

  test("Physical attacks should apply damage minus defense and require an equipped weapon"):
    val knight = new Knight("Arthur", 100, 15, 50)
    val enemy = new Enemy("Orc", 50, 25, 10, 30)
    val sword = new Sword("Excalibur", 35, 12, knight)
    val attack = new Attack()

    intercept[RequirementNotMetException] {
      knight.executeAction(attack, enemy)
    }

    knight.executeAction(new EquipWeapon(List(sword)), sword)
    assertEquals(knight.actionBar, 56.0)

    knight.executeAction(attack, enemy)
    assertEquals(enemy.hp, 25)

    enemy.executeAction(attack, knight)
    assertEquals(knight.hp, 90)

    knight.unequipWeapon()
    assertEquals(knight.weaponSlot, None)
    assertEquals(knight.actionBar, 50.0)
    assertEquals(knight.getAttackDamage, 0)

  test("Enemies and defeated characters cannot consume potions"):
    val enemy = new Enemy("Goblin", 40, 20, 10, 20)
    val deadKnight = new Knight("Zero", 0, 10, 50)
    val healingPotion = new HealingPotion()
    val strengthPotion = new StrengthPotion()
    val manaPotion = new ManaPotion()
    val magicStrengthPotion = new MagicStrengthPotion()

    intercept[RequirementNotMetException] {
      enemy.executeAction(new ConsumePotion(List(healingPotion)), healingPotion)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new ConsumePotion(List(strengthPotion)), strengthPotion)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new ConsumePotion(List(manaPotion)), manaPotion)
    }
    intercept[RequirementNotMetException] {
      enemy.executeAction(new ConsumePotion(List(magicStrengthPotion)), magicStrengthPotion)
    }
    intercept[RequirementNotMetException] {
      deadKnight.consumeHealingPotion(healingPotion)
    }

