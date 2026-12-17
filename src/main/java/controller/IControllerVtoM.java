package controller;

/* interface for the UI */
/**
 * The controller as seen by the user interface (View to Model).
 * <p>
 * The buttons of the UI call these methods to start a run and to control its speed.
 */
public interface IControllerVtoM {
		/** Starts a new simulation run with the settings on the Set up screen. */
		public void startSimulation();

		/** Makes the running simulation faster (shorter delay between events). */
		public void increaseSpeed();

		/** Makes the running simulation slower (longer delay between events). */
		public void decreaseSpeed();

		/**
		 * Gives the delay between events of the current run.
		 *
		 * @return the delay in milliseconds
		 */
		public long getCurrentDelay();

		/** Runs the rest of the simulation without any delay. */
	    public void skipToEnd();
}
