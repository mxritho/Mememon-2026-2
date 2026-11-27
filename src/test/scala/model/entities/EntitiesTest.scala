package cl.uchile.dcc.model.entities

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