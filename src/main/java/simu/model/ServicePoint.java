package simu.model;

import eduni.distributions.ContinuousGenerator;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import simu.framework.*;

/**
 * One service point of the clinic (a room) with its queue.
 * <p>
 * The first customer of the queue is the one in service while the point is reserved.
 * When a service begins, the service time is drawn from a random distribution and the
 * end of the service is put into the event list. The service point also collects its
 * statistics: served patients, waiting time, busy time and the longest queue.
 * <p>
 * The reception has two distributions: one for check-in, and one for payment at the
 * last stop of a patient's route.
 */
public class ServicePoint {
	/** The patients in this service point; the first one is in service while {@link #reserved}. */
	private LinkedList<Customer> queue = new LinkedList<>(); // Data Structure used
	/** Gives the service times. */
	private ContinuousGenerator generator;
	/** Gives the service times of payment (last stop), or {@code null} if there is no payment here. */
	private ContinuousGenerator paymentGenerator;
	/** The event list where the end of service goes. */
	private EventList eventList;
	/** The event type that ends a service here. */
	private EventType eventTypeScheduled;
	//Queuestrategy strategy; // option: ordering of the customer ???????
	/** {@code true} while a patient is in service. */
	private boolean reserved = false;
	/** The name shown in the results, for example "Dentist". */
	private final String name;
	/** How many patients have been served. */
	private int served = 0;
	/** Waiting time of all patients in this queue together. */
	private double totalWaitingTime = 0;
	/** Service time of all services together. */
	private double totalBusyTime = 0;
	/** The longest queue (without the patient in service). */
	private int maxQueueLength = 0;

	/**
	 * Creates a service point with one service time distribution.
	 *
	 * @param name      the name shown in the results
	 * @param generator gives the service times
	 * @param eventList the event list where the end of service goes
	 * @param type      the event type that ends a service here
	 */
	public ServicePoint(String name, ContinuousGenerator generator, EventList eventList, EventType type){
		this(name, generator, null, eventList, type);
	}

	/**
	 * Creates a service point with a separate distribution for the payment at the last stop
	 * (used for the reception).
	 *
	 * @param name             the name shown in the results
	 * @param generator        gives the service times
	 * @param paymentGenerator gives the service times at a patient's last stop, or {@code null}
	 * @param eventList        the event list where the end of service goes
	 * @param type             the event type that ends a service here
	 */
	public ServicePoint(String name, ContinuousGenerator generator, ContinuousGenerator paymentGenerator,
						EventList eventList, EventType type){
		this.name = name;
		this.eventList = eventList;
		this.generator = generator;
		this.paymentGenerator = paymentGenerator;
		this.eventTypeScheduled = type;
	}

	/**
	 * Puts a customer at the end of the queue and marks when they started waiting.
	 *
	 * @param a the customer who joins the queue
	 */
	public void addQueue(Customer a) {	// The first customer of the queue is always in service
		a.setQueueStart(Clock.getInstance().getClock());
		queue.add(a);
		maxQueueLength = Math.max(maxQueueLength, queue.size() - 1);
	}

	/**
	 * Ends the service: takes the served customer out of the queue and frees the service point.
	 *
	 * @return the customer who was served
	 */
	public Customer removeQueue() {		// Remove serviced customer
		reserved = false;
		served++;
		return queue.poll();
	}


	/**
	 * Begins the service of the first customer in the queue. Their waiting time is recorded,
	 * a service time is drawn, and the end of the service is added to the event list.
	 *
	 * @throws IllegalStateException if the distribution gives NaN or infinity
	 */
	public void beginService() {		// Begins a new service, customer is on the queue during the service
		Customer c = queue.peek();
		Trace.out(Trace.Level.INFO, "Starting a new service at " + name + " for the customer #" + c.getId());

		double wait = Clock.getInstance().getClock() - c.getQueueStart();
		c.addWaitingTime(wait);
		totalWaitingTime += wait;

		reserved = true;
		ContinuousGenerator g = (paymentGenerator != null && c.isLastStop()) ? paymentGenerator : generator;
		double sample = g.sample();
		if (Double.isNaN(sample) || Double.isInfinite(sample)) {
			throw new IllegalStateException("Invalid service time at " + name + ": " + sample
					+ " (check the distribution parameters and seed)");
		}
		double serviceTime = Math.max(0, sample);

		totalBusyTime += serviceTime;
		eventList.add(new Event(eventTypeScheduled, Clock.getInstance().getClock() + serviceTime));
	}

	/**
	 * The patient being served now, or null if the room is free.
	 *
	 * @return a copy of the patient in service, or {@code null}
	 */
	public Patient getInService() {
    	return reserved && !queue.isEmpty() ? Patient.of(queue.getFirst()) : null;
	}

	/**
	 * The patients waiting in line, first in line first, without the one being served.
	 *
	 * @return copies of the waiting patients
	 */
	public List<Patient> getWaiting() {
		List<Patient> list = new ArrayList<>();
		for (int i = reserved ? 1 : 0; i < queue.size(); i++) {   // queue.get(0) is in service while reserved
			list.add(Patient.of(queue.get(i)));
		}
		return list;
	}

	/**
	 * Tells if a patient is in service now.
	 *
	 * @return {@code true} if the service point is busy
	 */
	public boolean isReserved(){
		return reserved;
	}

	/**
	 * Tells if there is anyone in the queue (in service or waiting).
	 *
	 * @return {@code true} if the queue is not empty
	 */
	public boolean isOnQueue(){
		return !queue.isEmpty();
	}

	/**
	 * Gives the name of the service point.
	 *
	 * @return the name, for example "Dentist"
	 */
	public String getName() { return name; }

	/**
	 * Gives how many patients have been served.
	 *
	 * @return the number of finished services
	 */
	public int getServed() { return served; }

	/**
	 * Gives the service time of all services together.
	 *
	 * @return the total busy time
	 */
	public double getTotalBusyTime() { return totalBusyTime; }

	/**
	 * Gives the waiting time of all patients in this queue together.
	 *
	 * @return the total waiting time
	 */
	public double getTotalWaitingTime() { return totalWaitingTime; }

	/**
	 * Gives the longest queue there has been, without the patient in service.
	 *
	 * @return the maximum queue length
	 */
	public int getMaxQueueLength() { return maxQueueLength; }

	/**
	 * Gives the average waiting time in this queue.
	 *
	 * @return total waiting time divided by served patients, or 0 if no one has been served
	 */
	public double getAverageWaitingTime() {
		return served == 0 ? 0 : totalWaitingTime / served;
	}

	/**
	 * Gives the share of the time the service point was busy.
	 *
	 * @param totalTime the time to compare with, for example how long the clinic was open
	 * @return busy time divided by {@code totalTime}, or 0 if {@code totalTime} is 0 or less
	 */
	public double getUtilization(double totalTime) {
		return totalTime <= 0 ? 0 : totalBusyTime / totalTime;
	}
}
