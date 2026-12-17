package simu.framework;
import eduni.distributions.*;
import simu.model.EventType;

/**
 * Creates the arrival events of new customers.
 * <p>
 * Each call of {@link #generateNextEvent()} puts one new arrival into the event list,
 * a random time after the current clock. The time between arrivals comes from the
 * given random number generator.
 */
public class ArrivalProcess {
	/** Gives the time between two arrivals. */
	private ContinuousGenerator generator;
	/** The event list where the arrival events go. */
	private EventList eventList;
	/** The type of the created events. */
	private EventType type;

	/**
	 * Creates an arrival process.
	 *
	 * @param g    random number generator for the time between arrivals
	 * @param tl   the event list where the arrival events are added
	 * @param type the event type of the arrival events
	 */
	public ArrivalProcess(ContinuousGenerator g, EventList tl, EventType type) {
		this.generator = g;
		this.eventList = tl;
		this.type = type;
	}

	/** Adds the next arrival event to the event list: now + a random time between arrivals. */
	public void generateNextEvent() {
		Event t = new Event(type, Clock.getInstance().getClock() + generator.sample());
		eventList.add(t);
	}

}
