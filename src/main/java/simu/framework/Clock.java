package simu.framework;

/**
 * The simulation clock (singleton).
 * <p>
 * There is only one clock in the program; get it with {@link #getInstance()}.
 * The time is in simulated minutes, not real time.
 */
public class Clock {
	/** The current simulation time. */
	private double clock;
	/** The only instance of the clock. */
	private static Clock instance;

	/** Private, so the only clock is made by {@link #getInstance()}. */
	private Clock(){
		clock = 0;
	}

	/**
	 * Gives the only clock, and creates it on the first call.
	 *
	 * @return the simulation clock
	 */
	public static Clock getInstance(){
		if (instance == null){
			instance = new Clock();
		}
		return instance;
	}

	/**
	 * Sets the simulation time.
	 *
	 * @param clock the new time
	 */
	public void setClock(double clock){
		this.clock = clock;
	}

	/**
	 * Gives the current simulation time.
	 *
	 * @return the current time
	 */
	public double getClock(){
		return clock;
	}
}
