package simu.model;

import simu.framework.*;

/**
 * One patient of the dental clinic, as the simulation engine sees it.
 * <p>
 * A customer has a visit reason, and the reason decides the route through the clinic
 * (for example Reception, X-ray, Dentist, Reception). The customer remembers where on the
 * route it is, and collects its own arrival, removal and waiting times.
 * The UI never gets these objects; it gets small {@link Patient} copies instead.
 */
public class Customer {
	/** When the customer arrived at the clinic. */
	private double arrivalTime;
	/** When the customer left the clinic. */
	private double removalTime;
	/** Unique patient number, starting at 1 in every run. */
	private int id;
	/** The number the next new customer gets. */
	private static int i = 1;

	/** Why the patient came. */
	private VisitReason reason;
	/** The service points the patient visits, in order. */
	private ServicePointType[] route;
	/** At which stop of the route the patient is now (index into {@link #route}). */
	private int step = 0;               //at which stop of the route
	/** When the patient joined the current queue. */
	private double queueStart;
	/** Waiting time in all queues together. */
	private double totalWaitingTime = 0;


	/** Patient numbers start again at 1 (called when a new run starts). */
	public static void resetIds() {
		i = 1;
	}

	/**
	 * Creates a unique customer that arrives now (at the current clock time).
	 *
	 * @param reason why the patient came; it decides the route
	 */
	public Customer(VisitReason reason) {
		id = i++;
		this.reason = reason;
		this.route = reason.getRoute();
		arrivalTime = Clock.getInstance().getClock();
		Trace.out(Trace.Level.INFO, "New customer #" + id + " arrived at  " + arrivalTime);
	}

	/**
	 * Give the time when customer has been removed (from the system to be simulated)
	 * @return Customer removal time
	 */
	public double getRemovalTime() {
		return removalTime;
	}

	/**
	 * Mark the time when the customer has been removed (from the system to be simulated)
	 * @param removalTime Customer removal time
	 */
	public void setRemovalTime(double removalTime) {
		this.removalTime = removalTime;
	}

	/**
	 * Give the time when the customer arrived to the system to be simulated
	 * @return Customer arrival time
	 */
	public double getArrivalTime() {
		return arrivalTime;
	}

	/**
	 * Mark the time when the customer arrived to the system to be simulated
	 * @param arrivalTime Customer arrival time
	 */
	public void setArrivalTime(double arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	/**
	 * Get the (unique) customer id
	 * @return Customer id
	 */
	public int getId() {
		return id;
	}


	//add specific methods for the patient to get the route, step, and reason

	/**
	 * Gives the reason of the visit.
	 *
	 * @return the visit reason
	 */
	public VisitReason getReason() {
		return reason;
	}

	/**
	 * Gives the service point where the patient is now.
	 *
	 * @return the current stop of the route
	 */
	public ServicePointType getCurrentStop() {
		return route[step];
	}

	/**
	 * Moves the patient to the next stop of the route.
	 *
	 * @return the next service point, or {@code null} if the route is over and the patient leaves
	 */
	public ServicePointType nextStop() {
		step++;
		if (step < route.length) {
			return route[step];
		} else {
			return null; // return null if patient leaves the clinic
		}
	}

	/**
	 * Tells if the patient is at the last stop of the route (paying at the reception).
	 *
	 * @return {@code true} at the last stop
	 */
	public boolean isLastStop() {
		return step == route.length - 1;
	}

	/**
	 * Gives the time when the patient joined the current queue.
	 *
	 * @return the queue start time
	 */
	public double getQueueStart() {
		return queueStart;
	}

	/**
	 * Marks the time when the patient joined a queue.
	 *
	 * @param queueStart the queue start time
	 */
	public void setQueueStart(double queueStart) {
		this.queueStart = queueStart;
	}

	/**
	 * Gives the waiting time in all queues together.
	 *
	 * @return the total waiting time
	 */
	public double getTotalWaitingTime() {
		return totalWaitingTime;
	}

	/**
	 * Adds the time waited in one queue to the total waiting time.
	 *
	 * @param t the time waited
	 */
	public void addWaitingTime(double t) {
		totalWaitingTime += t;
	}

	/**
	 * Gives how long the patient was in the clinic: removal time minus arrival time.
	 *
	 * @return the time spent in the clinic
	 */
	public double getTimeSpent() {
		return removalTime - arrivalTime;  //total time spent in the system
	}

	/**
	 * Report the measured variables of the customer. In this case to the diagnostic output.
	 */
	public void reportResults() {
		Trace.out(Trace.Level.INFO, "\nCustomer " + id + " ready! ");
		Trace.out(Trace.Level.INFO, "Customer "   + id + " arrived: " + arrivalTime);
		Trace.out(Trace.Level.INFO,"Customer "    + id + " removed: " + removalTime);
		Trace.out(Trace.Level.INFO,"Customer "    + id + " stayed: "  + (removalTime - arrivalTime));
		Trace.out(Trace.Level.INFO,"Customer "    + id + " waited: "  + totalWaitingTime);
	}
}
