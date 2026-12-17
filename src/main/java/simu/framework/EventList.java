package simu.framework;

import java.util.PriorityQueue;

/**
 * The future events of the simulation, kept in time order (a priority queue).
 */
public class EventList {
	/** The events; the earliest is at the head. */
	private PriorityQueue<Event> lista = new PriorityQueue<Event>();

	/** Creates an empty event list. */
	public EventList() {
	}

	/**
	 * Removes and gives the earliest event.
	 *
	 * @return the earliest event
	 * @throws java.util.NoSuchElementException if the list is empty
	 */
	public Event remove(){
		return lista.remove();
	}

	/**
	 * Adds an event to the list.
	 *
	 * @param t the event to add
	 */
	public void add(Event t){
		lista.add(t);
	}

	/**
	 * Gives the time of the earliest event, without removing it.
	 *
	 * @return the time of the next event
	 */
	public double getNextTime(){
		return lista.peek().getTime();
	}

	/**
	 * Tells if there are no more events.
	 *
	 * @return {@code true} if the list is empty
	 */
	public boolean isEmpty() {
		return lista.isEmpty();
	}
}
