package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.entities.{Knight, WhiteMage}

class ItemsTest extends munit.FunSuite:
  private var knight: Option[Knight] = None
  private var mage: Option[WhiteMage] = None

  override def beforeEach(context: BeforeEach): Unit =
    knight = Some(new Knight("Arthur", 100, 50, 80))
    mage = Some(new WhiteMage("Merlin", 70, 20, 40, 100))

  test("Weapons should initialize correctly with their attributes"):
    val k = knight.get
    val m = mage.get
    val sword = new Sword("Excalibur", 30, 15, k)
    val dagger = new Dagger("Iron Dagger", 10, 5, k)
    val bow = new Bow("Stormwind", 20, 10, k)
    val wand = new Wand("The Elder Wand", 5, 3, m, 40)
    val staff = new Staff("Emberfall Staff", 15, 8, m, 60)

    assertEquals(sword.name, "Excalibur")
    assertEquals(sword.attackPoints, 30)
    assertEquals(sword.weight, 15)
    assertEquals(sword.owner, k)
    assertEquals(dagger.attackPoints, 10)
    assertEquals(bow.weight, 10)
    assertEquals(wand.manaPower, 40)
    assertEquals(staff.manaPower, 60)

  test("Potions should initialize with default and custom names"):
    assertEquals(new Healing().name, "Healing Potion")
    assertEquals(new Strength().name, "Strength Potion")
    assertEquals(new Mana().name, "Mana Potion")
    assertEquals(new MagicStrength().name, "Magic Strength Potion")
    assertEquals(new Healing("Massive Healing Potion").name, "Massive Healing Potion")