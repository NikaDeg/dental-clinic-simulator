package simu.framework;

/**
 * One event of the simulation: what happens ({@link IEventType}) and when.
 * <p>
 * Events are ordered by time, so the {@link EventList} gives the earliest first.
 */
public class Event implements Comparable<Event> {
	/** What kind of event this is. */
	private IEventType type;
	/** When the event happens, in simulation time. */
	private double time;

	/**
	 * Creates an event.
	 *
	 * @param type what kind of event
	 * @param time when it happens
	 */
	public Event(IEventType type, double time) {
		this.type = type;
		this.time = time;
	}

	/**
	 * Sets the type of the event.
	 *
	 * @param type the new type
	 */
	public void setType(IEventType type) {
		this.type = type;
	}

	/**
	 * Gives the type of the event.
	 *
	 * @return the event type
	 */
	public IEventType getType() {
		return type;
	}

	/**
	 * Sets the time of the event.
	 *
	 * @param time the new time
	 */
	public void setTime(double time) {
		this.time = time;
	}

	/**
	 * Gives the time of the event.
	 *
	 * @return when the event happens
	 */
	public double getTime() {
		return time;
	}

	/**
	 * Compares two events by their time.
	 *
	 * @param arg the other event
	 * @return a negative number if this event is earlier, a positive number if it is later, 0 if at the same time
	 */
	@Override
	public int compareTo(Event arg) {
		if (this.time < arg.time) return -1;
		else if (this.time > arg.time) return 1;
		return 0;
	}
}
