package cl.uchile.dcc.turnscheduler

import cl.uchile.dcc.model.entities.{Enemy, Knight}

class TurnSchedulerTest extends munit.FunSuite:
  private var scheduler: Option[TurnScheduler] = None
  private var knight: Option[Knight] = None
  private var goblin: Option[Enemy] = None

  override def beforeEach(context: BeforeEach): Unit =
    scheduler = Some(new TurnScheduler())
    knight = Some(new Knight("Rodrigo", 75, 50, 90))
    goblin = Some(new Enemy("Goblin", 30, 20, 15, 30))

  test("addUnit should add units to the turn scheduler without duplicates"):
    val sch = scheduler.get
    val k = knight.get
    val g = goblin.get
    sch.addUnit(k)
    sch.addUnit(k)
    assert(sch.calculateMaxActionBar().contains(k))
    assertEquals(sch.calculateMaxActionBar().size, 1)
    sch.addUnit(g)
    assertEquals(sch.calculateMaxActionBar().size, 2)

  test("removeUnit should remove units from the turn scheduler"):
    val sch = scheduler.get
    val k = knight.get
    val g = goblin.get
    sch.addUnit(k)
    sch.addUnit(g)
    sch.removeUnit(g)
    assertEquals(sch.calculateMaxActionBar().size, 1)

  test("calculateMaxActionBar should return the correct max bar per unit"):
    val sch = scheduler.get
    val k = knight.get
    val g = goblin.get
    sch.addUnit(k)
    sch.addUnit(g)
    val bars = sch.calculateMaxActionBar()
    assertEquals(bars(k), 90.0)
    assertEquals(bars(g), 30.0)

  test("resetActionBar should set the unit action bar to zero and ignore unregistered units"):
    val sch = scheduler.get
    val k = knight.get
    val g = goblin.get
    sch.resetActionBar(g)
    assert(!sch.isActionBarCompleted(g))
    sch.addUnit(k)
    sch.increaseAllActionBars(90)
    assert(sch.isActionBarCompleted(k))
    sch.resetActionBar(k)
    assert(!sch.isActionBarCompleted(k))

  test("increaseAllActionBars and isActionBarCompleted should track progress accurately"):
    val sch = scheduler.get
    val k = knight.get
    assert(!sch.isActionBarCompleted(k))
    sch.addUnit(k)
    assert(!sch.isActionBarCompleted(k))
    sch.increaseAllActionBars(20)
    assert(!sch.isActionBarCompleted(k))
    sch.increaseAllActionBars(71)
    assert(sch.isActionBarCompleted(k))

  test("readyInOrder should return ready units sorted from highest to lowest surplus"):
    val sch = scheduler.get
    val k = knight.get
    val g = goblin.get
    sch.addUnit(k)
    sch.addUnit(g)
    sch.increaseAllActionBars(100)
    val sortedList = sch.readyInOrder()
    assertEquals(sortedList.head, g)
    assertEquals(sortedList(1), k)

  test("getTurn should return the unit with highest surplus"):
    val sch = scheduler.get
    val k = knight.get
    val g = goblin.get
    assertEquals(sch.getTurn(), None)
    sch.addUnit(k)
    sch.addUnit(g)
    sch.increaseAllActionBars(100)
    assertEquals(sch.getTurn(), Some(g))
