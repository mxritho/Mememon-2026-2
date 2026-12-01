package cl.uchile.dcc.model.observer

trait Observer[T]:
  def update(subject: Subject[T], response: T): Unit