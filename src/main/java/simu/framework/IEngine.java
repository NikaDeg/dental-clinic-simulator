package simu.framework;

/* Controller uses this interface */
/**
 * The engine as seen by the controller: the settings it can change.
 */
public interface IEngine { // NEW
	/**
	 * Sets when the simulation stops (the clinic closes to new patients).
	 *
	 * @param time the simulation time, in minutes
	 */
	public void setSimulationTime(double time);

	/**
	 * Sets the pause between two rounds of the main loop.
	 *
	 * @param time the delay in milliseconds
	 */
	public void setDelay(long time);

	/**
	 * Gives the pause between two rounds of the main loop.
	 *
	 * @return the delay in milliseconds
	 */
	public long getDelay();
}
