package simu.framework;

import controller.IControllerMtoV;

/**
 * The base of a three-phase discrete event simulation, run in its own thread.
 * <p>
 * The main loop in {@link #run()} does, until {@link #simulate()} returns {@code false}:
 * <ol>
 *   <li><b>A phase:</b> moves the clock to the time of the next event,</li>
 *   <li><b>B phase:</b> runs every event that happens at that time ({@link #runEvent(Event)}),</li>
 *   <li><b>C phase:</b> starts whatever can start now ({@link #tryCEvents()}).</li>
 * </ol>
 * Between rounds the thread sleeps for the delay, so the user can follow the run.
 * A subclass in the {@code simu.model} package creates the service points and
 * defines what the events do.
 */
public abstract class Engine extends Thread implements IEngine {  // NEW DEFINITIONS
	/** Time when the simulation will be stopped (the clinic closes to new patients). */
	private double simulationTime = 0;	// time when the simulation will be stopped
	/** Pause between two rounds of the main loop, in milliseconds. */
	private long delay = 0;
	/** The simulation clock, kept here to make the code shorter. */
	private Clock clock;				// in order to simplify the code (clock.getClock() instead Clock.getInstance().getClock())

	/** The future events, in time order. */
	protected EventList eventList;
	/** The controller, used to send results to the UI. */
	protected IControllerMtoV controller; // NEW

	/**
	 * Creates an engine, resets the clock to 0 and makes an empty event list.
	 *
	 * @param controller the controller that receives the results
	 */
	public Engine(IControllerMtoV controller) {	// NEW
		this.controller = controller;  			// NEW
		clock = Clock.getInstance();
		clock.setClock(0);						// Clock is a singleton, reset it for every new simulation
		eventList = new EventList();
		/* Service Points are created in simu.model-package's class who is inheriting the Engine class */
	}

	@Override
	public void setSimulationTime(double time) {
		simulationTime = time;
	}

	/**
	 * Gives the time when the simulation stops (the clinic closes to new patients).
	 *
	 * @return the simulation time
	 */
	protected double getSimulationTime() {
		return simulationTime;
	}

	@Override // NEW
	public void setDelay(long time) {
		this.delay = time;
	}

	@Override // NEW
	public long getDelay() {
		return delay;
	}

	/**
	 * The main loop of the simulation (A, B and C phases), then {@link #results()}.
	 * Runs in the engine thread; start it with {@link Thread#start()}, never call it directly.
	 */
	@Override
	public void run() {
		initialization(); // creating, e.g., the first event

		while (simulate()){
			delay(); // NEW
			clock.setClock(currentTime());
			runBEvents();
			tryCEvents();
		}

		results();
	}

	/** B phase: runs every event whose time is the current clock time. */
	private void runBEvents() {
		while (!eventList.isEmpty() && eventList.getNextTime() == clock.getClock()){
			runEvent(eventList.remove());
		}
	}

	/**
	 * A phase: the time of the next event.
	 *
	 * @return the time of the first event in the event list
	 */
	private double currentTime(){
		return eventList.getNextTime();
	}

	/**
	 * Tells if the main loop should go on.
	 *
	 * @return {@code true} while the clock is before the simulation time
	 */
	protected boolean simulate() {
		Trace.out(Trace.Level.INFO, "Time is: " + clock.getClock());
		return clock.getClock() < simulationTime;
	}

	/** Sleeps for the delay, so the user can follow the run on the screen. */
	private void delay() { // NEW
		Trace.out(Trace.Level.INFO, "Delay " + delay);
		try {
			sleep(delay);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/** Prepares the run, for example creates the first arrival event. */
	protected abstract void initialization(); 	// Defined in simu.model-package's class who is inheriting the Engine class

	/**
	 * Handles one B event (an event from the event list).
	 *
	 * @param t the event to handle
	 */
	protected abstract void runEvent(Event t);	// Defined in simu.model-package's class who is inheriting the Engine class

	/** C phase: starts the services that can start now. */
	protected abstract void tryCEvents();		// Defined in simu.model-package's class who is inheriting the Engine class

	/** Collects and reports the results when the run is over. */
	protected abstract void results(); 			// Defined in simu.model-package's class who is inheriting the Engine class
}
