package cl.uchile.dcc.model.observer

/**
 * Generic contract for observers notified when a subject publishes an event.
 *
 * @tparam T The type of notification payload received from the subject.
 */
trait Observer[T]:
  /**
   * Handles a notification emitted by an observed subject.
   *
   * @param subject  The subject that triggered the notification.
   * @param response The notification payload describing the event.
   */
  def update(subject: Subject[T], response: T): Unit