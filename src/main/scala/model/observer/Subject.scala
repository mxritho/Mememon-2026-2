package cl.uchile.dcc.model.observer

/**
 * Generic contract for observable subjects that manage and notify observers.
 *
 * @tparam T The type of notification payload sent to observers.
 */
trait Subject[T]:
  /**
   * Registers an observer to receive future notifications.
   *
   * @param observer The observer to attach.
   */
  def attach(observer: Observer[T]): Unit

  /**
   * Unregisters an observer so it no longer receives notifications.
   *
   * @param observer The observer to detach.
   */
  def detach(observer: Observer[T]): Unit

  /**
   * Notifies all currently attached observers with the given payload.
   *
   * @param notification The event payload to broadcast.
   */
  def notifyObservers(notification: T): Unit