package cl.uchile.dcc.model.observer

import scala.collection.mutable

/**
 * Reusable base implementation of the [[Subject]] contract using an ordered set
 * to prevent duplicate observer registrations while preserving notification order.
 *
 * @tparam T The type of notification payload sent to observers.
 */
class BaseSubject[T] protected() extends Subject[T]:
  private val observers: mutable.Set[Observer[T]] = mutable.LinkedHashSet.empty[Observer[T]]

  /**
   * Registers an observer to receive future notifications.
   *
   * @param observer The observer to attach.
   */
  override def attach(observer: Observer[T]): Unit =
    observers += observer

  /**
   * Unregisters an observer so it no longer receives notifications.
   *
   * @param observer The observer to detach.
   */
  override def detach(observer: Observer[T]): Unit =
    observers -= observer

  /**
   * Notifies all currently attached observers with the given payload.
   *
   * @param notification The event payload to broadcast.
   */
  override def notifyObservers(notification: T): Unit =
    for observer <- observers do observer.update(this, notification)