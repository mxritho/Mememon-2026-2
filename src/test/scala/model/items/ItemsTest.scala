package cl.uchile.dcc.model.items

import cl.uchile.dcc.model.actions.{Attack, ConsumePotion, EquipWeapon, Move}
import cl.uchile.dcc.model.entities.*
import cl.uchile.dcc.model.exceptions.{InvalidTargetException, RequirementNotMetException}
import cl.uchile.dcc.model.map.BoardPanel

class ItemsTest extends munit.FunSuite:
  private var knight: Option[Knight] = None
  private var archer: Option[Archer] = None
  private var thief: Option[Thief] = None
  private var blackMage: Option[BlackMage] = None
  private var whiteMage: Option[WhiteMage] = None

  override def beforeEach(context: BeforeEach): Unit =
    knight = Some(new Knight("Arthur", 100, 20, 80))
    archer = Some(new Archer("Robin", 90, 15, 50))
    thief = Some(new Thief("Theo", 80, 10, 40))
    blackMage = Some(new BlackMage("Vivi", 70, 10, 35, 100))
    whiteMage = Some(new WhiteMage("Merlin", 70, 20, 40, 100))

  test("Weapons should initialize correctly with their attributes"):
    val k = knight.get
    val m = whiteMage.get
    val sword = new Sword("Excalibur", 30, 15, k)
    val dagger = new Dagger("Iron Dagger", 10, 5, k)
    val bow = new Bow("Stormwind", 20, 10, k)
    val wand = new Wand("The Elder Wand", 5, 3, m, 40)
    val staff = new Staff("Emberfall Staff", 15, 8, m, 60)

    assertEquals(sword.name, "Excalibur")
    assertEquals(sword.attackPoints, 30)
    assertEquals(sword.weight, 15)
    assertEquals(sword.owner, k)
    assertEquals(sword.toString, "Excalibur")
    assertEquals(dagger.attackPoints, 10)
    assertEquals(bow.weight, 10)
    assertEquals(wand.manaPower, 40)
    assertEquals(staff.manaPower, 60)

  test("Each character class should equip only allowed weapons and be able to unequip them"):
    val k = knight.get
    val a = archer.get
    val t = thief.get
    val bm = blackMage.get
    val wm = whiteMage.get

    val sword = new Sword("Sword", 20, 10, k)
    val dagger = new Dagger("Dagger", 15, 5, k)
    val bow = new Bow("Bow", 18, 8, a)
    val wand = new Wand("Wand", 8, 4, wm, 30)
    val staff = new Staff("Staff", 12, 9, bm, 45)
    val equip = new EquipWeapon(List(sword, dagger, bow, wand, staff))

    k.executeAction(equip, sword)
    assertEquals(k.weaponSlot, Some(sword))
    k.executeAction(equip, dagger)
    assertEquals(k.weaponSlot, Some(dagger))
    k.executeAction(equip, bow)
    assertEquals(k.weaponSlot, Some(bow))
    intercept[RequirementNotMetException] {
      k.executeAction(equip, wand)
    }
    intercept[RequirementNotMetException] {
      k.executeAction(equip, staff)
    }
    k.unequipWeapon()
    assertEquals(k.weaponSlot, None)

    a.executeAction(equip, sword)
    a.executeAction(equip, bow)
    a.executeAction(equip, wand)
    assertEquals(a.weaponSlot, Some(wand))
    intercept[RequirementNotMetException] {
      a.executeAction(equip, dagger)
    }
    intercept[RequirementNotMetException] {
      a.executeAction(equip, staff)
    }

    t.executeAction(equip, sword)
    t.executeAction(equip, dagger)
    assertEquals(t.weaponSlot, Some(dagger))
    intercept[RequirementNotMetException] {
      t.executeAction(equip, bow)
    }
    intercept[RequirementNotMetException] {
      t.executeAction(equip, wand)
    }
    intercept[RequirementNotMetException] {
      t.executeAction(equip, staff)
    }

    bm.executeAction(equip, dagger)
    bm.executeAction(equip, wand)
    bm.executeAction(equip, staff)
    assertEquals(bm.weaponSlot, Some(staff))
    intercept[RequirementNotMetException] {
      bm.executeAction(equip, sword)
    }
    intercept[RequirementNotMetException] {
      bm.executeAction(equip, bow)
    }

    wm.executeAction(equip, bow)
    wm.executeAction(equip, wand)
    wm.executeAction(equip, staff)
    assertEquals(wm.weaponSlot, Some(staff))
    intercept[RequirementNotMetException] {
      wm.executeAction(equip, sword)
    }
    intercept[RequirementNotMetException] {
      wm.executeAction(equip, dagger)
    }

  test("Potions should initialize with default and custom names"):
    assertEquals(new HealingPotion().name, "Healing Potion")
    assertEquals(new StrengthPotion().name, "Strength Potion")
    assertEquals(new ManaPotion().name, "Mana Potion")
    assertEquals(new MagicStrengthPotion().name, "Magic Strength Potion")
    assertEquals(new HealingPotion("Massive Healing Potion").name, "Massive Healing Potion")

  test("HealingPotion and StrengthPotion should apply their exact effects and be removed from inventory"):
    val k = knight.get
    val healingPotion = new HealingPotion()
    val strengthPotion = new StrengthPotion()
    val consume = new ConsumePotion(List(healingPotion, strengthPotion))

    intercept[RequirementNotMetException] {
      k.executeAction(consume, healingPotion)
    }

    k.receiveMagicDamage(40)
    assertEquals(k.hp, 60)
    k.addItem(healingPotion)
    k.executeAction(consume, healingPotion)
    assertEquals(k.hp, 80)
    assert(!k.inventory.contains(healingPotion))

    val extraHeal = new HealingPotion()
    k.addItem(extraHeal)
    k.executeAction(consume, extraHeal)
    assertEquals(k.hp, 100)
    val overflowHeal = new HealingPotion()
    k.addItem(overflowHeal)
    k.executeAction(consume, overflowHeal)
    assertEquals(k.hp, 100)

    k.addItem(strengthPotion)
    k.executeAction(consume, strengthPotion)
    assertEquals(k.defense, 23)
    assert(!k.inventory.contains(strengthPotion))

  test("ManaPotion and MagicStrengthPotion should work for magic characters and fail for common characters"):
    val k = knight.get
    val bm = blackMage.get
    val manaPotion = new ManaPotion()
    val magicStrengthPotion = new MagicStrengthPotion()
    val consume = new ConsumePotion(List(manaPotion, magicStrengthPotion))
    k.addItem(manaPotion)
    k.addItem(magicStrengthPotion)
    intercept[RequirementNotMetException] {
      k.executeAction(consume, manaPotion)
    }
    intercept[RequirementNotMetException] {
      k.executeAction(consume, magicStrengthPotion)
    }

    val staff = new Staff("Staff", 10, 8, bm, 40)
    bm.executeAction(new EquipWeapon(List(staff)), staff)
    val panel = new BoardPanel(0, 0)
    bm.executeAction(new cl.uchile.dcc.model.actions.Meteor(), panel)
    assertEquals(bm.manaPoints, 50)

    bm.addItem(manaPotion)
    bm.executeAction(consume, manaPotion)
    assertEquals(bm.manaPoints, 80)
    assert(!bm.inventory.contains(manaPotion))

    val extraMana = new ManaPotion()
    bm.addItem(extraMana)
    bm.executeAction(consume, extraMana)
    assertEquals(bm.manaPoints, 100)

  test("Items should reject invalid target actions with InvalidTargetException"):
    val k = knight.get
    val sword = new Sword("Sword", 20, 10, k)
    val potion = new HealingPotion()
    val panel = new BoardPanel(0, 0)
    k.executeAction(new EquipWeapon(List(sword)), sword)

    intercept[InvalidTargetException] {
      k.executeAction(new Attack(), sword)
    }
    intercept[InvalidTargetException] {
      k.executeAction(new Move(panel), sword)
    }
    intercept[InvalidTargetException] {
      k.executeAction(new EquipWeapon(), potion)
    }
    intercept[InvalidTargetException] {
      k.executeAction(new ConsumePotion(), sword)
    }
    intercept[InvalidTargetException] {
      sword.receiveDamage(10)
    }
    intercept[InvalidTargetException] {
      sword.receiveMagicDamage(10)
    }
    intercept[InvalidTargetException] {
      sword.receiveThunder(10)
    }
    intercept[InvalidTargetException] {
      sword.receiveMeteor(10)
    }
    intercept[InvalidTargetException] {
      sword.receiveHealing(10)
    }
    intercept[InvalidTargetException] {
      sword.receivePurification(10)
    }
    intercept[InvalidTargetException] {
      sword.receiveAction(new Attack(), k)
    }
