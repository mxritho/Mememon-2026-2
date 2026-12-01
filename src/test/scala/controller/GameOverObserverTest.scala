package cl.uchile.dcc.controller

import cl.uchile.dcc.model.actions.{Attack, EquipWeapon, Meteor}
import cl.uchile.dcc.model.entities.*
import cl.uchile.dcc.model.items.{Staff, Sword}
import cl.uchile.dcc.model.map.BoardPanel
import cl.uchile.dcc.model.observer.{Observer, Subject}

class GameOverObserverTest extends munit.FunSuite:

  private var controller: Option[GameController] = None

  override def beforeEach(context: BeforeEach): Unit =
    controller = Some(new GameController())

  test("Subject should support attach, prevent duplicates, preserve order, and support detach"):
    val enemy = new Enemy("Slime", 10, 5, 0, 20)
    var events: List[String] = List()

    val firstObserver = new Observer[GameUnit]:
      override def update(subject: Subject[GameUnit], response: GameUnit): Unit =
        events = events :+ s"first:${response.name}"

    val secondObserver = new Observer[GameUnit]:
      override def update(subject: Subject[GameUnit], response: GameUnit): Unit =
        events = events :+ s"second:${response.name}"

    enemy.attach(firstObserver)
    enemy.attach(firstObserver)
    enemy.attach(secondObserver)
    enemy.detach(secondObserver)

    enemy.receiveDamage(5)
    assertEquals(events, List())

    enemy.receiveDamage(10)
    assertEquals(events, List("first:Slime"))

    enemy.receiveDamage(10)
    assertEquals(events, List("first:Slime"))

  test("Player should only notify observers when every unit in the team is defeated"):
    val e1 = new Enemy("Goblin 1", 20, 10, 0, 20)
    val e2 = new Enemy("Goblin 2", 20, 10, 0, 20)
    val team = new Player(List(e1, e2), "Enemy Team")
    var notifications: List[String] = List()

    team.attach(new Observer[Player]:
      override def update(subject: Subject[Player], response: Player): Unit =
        notifications = notifications :+ response.name
    )

    e1.receiveDamage(20)
    assert(team.isAlive)
    assertEquals(notifications, List())

    e2.receiveDamage(20)
    assert(!team.isAlive)
    assertEquals(notifications, List("Enemy Team"))

  test("GameController should immediately notify and deliver a game-over message when a team is defeated"):
    val ctrl = controller.get
    val knight = new Knight("Arthur", 100, 10, 10)
    val sword = new Sword("Excalibur", 50, 0, knight)
    knight.executeAction(new EquipWeapon(List(sword)), sword)

    val goblin1 = new Enemy("Goblin 1", 20, 10, 0, 50)
    val goblin2 = new Enemy("Goblin 2", 20, 10, 0, 60)

    val heroTeam = new Player(List(knight), "Heroes")
    val enemyTeam = new Player(List(goblin1, goblin2), "Monsters")

    ctrl.registerPlayer(heroTeam)
    ctrl.registerPlayer(heroTeam)
    ctrl.registerPlayer(enemyTeam)

    assertEquals(ctrl.players.size, 2)
    assert(!ctrl.isGameOver)
    assertEquals(ctrl.statusMessage, "Game in progress.")

    assertEquals(ctrl.decideNextTurn(), Some(knight))
    val normalMessage = ctrl.executeAction(new Attack(), goblin1)
    assertEquals(normalMessage, "Arthur executed Attack.")
    assert(!ctrl.isGameOver)
    assertEquals(goblin1.hp, 0)

    assertEquals(ctrl.decideNextTurn(), Some(knight))
    val gameOverMessage = ctrl.executeAction(new Attack(), goblin2)
    assert(ctrl.isGameOver)
    assertEquals(gameOverMessage, "Game Over! Monsters has been defeated.")
    assertEquals(ctrl.statusMessage, "Game Over! Monsters has been defeated.")
    assert(gameOverMessage != normalMessage)

    assertEquals(ctrl.decideNextTurn(), None)
    val blockedMessage = ctrl.executeAction(new Attack(), goblin2)
    assertEquals(blockedMessage, "Game Over! Monsters has been defeated.")

    ctrl.resetGameState()
    assert(!ctrl.isGameOver)
    assertEquals(ctrl.statusMessage, "Game in progress.")

  test("GameController should transition to GameOverState immediately when AoE Meteor wipes a team"):
    val ctrl = controller.get
    val mage = new BlackMage("Vivi", 80, 10, 10, 100)
    val staff = new Staff("Astral Staff", 10, 0, mage, 40)
    mage.executeAction(new EquipWeapon(List(staff)), staff)

    val e1 = new Enemy("Slime 1", 30, 5, 5, 50)
    val e2 = new Enemy("Slime 2", 35, 5, 5, 60)
    val panel = new BoardPanel(1, 1)
    panel.addUnit(e1)
    panel.addUnit(e2)

    ctrl.registerPlayer(new Player(List(mage), "Mages"))
    ctrl.registerPlayer(new Player(List(e1, e2), "Slimes"))

    assertEquals(ctrl.decideNextTurn(), Some(mage))
    val msg = ctrl.executeAction(new Meteor(), panel)
    assert(ctrl.isGameOver)
    assertEquals(msg, "Game Over! Slimes has been defeated.")
