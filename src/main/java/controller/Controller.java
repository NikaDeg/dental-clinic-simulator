package controller;

import java.util.List;
import java.util.Map;

import javafx.application.Platform;
import simu.framework.IEngine;
import simu.model.MyEngine;
import simu.model.ServicePoint;
import simu.model.ServicePointType;
import simu.model.Patient;
import view.ISimulatorUI;
import simu.model.ServicePoint;
import simu.model.ServicePointType;
import java.util.Map;

/**
 * The controller of the MVC structure: it connects the user interface and the simulation engine.
 * <p>
 * The UI calls it through {@link IControllerVtoM} (start a run, change the speed),
 * and the engine calls it through {@link IControllerMtoV} (send results to the screen).
 * The engine runs in its own thread, so every call towards the UI is passed to the
 * JavaFX application thread with {@link Platform#runLater(Runnable)}.
 */
public class Controller implements IControllerVtoM, IControllerMtoV {   // NEW
	/** The engine of the current run, or {@code null} before the first run. */
	private IEngine engine;
	/** The user interface that gives the settings and shows the results. */
	private ISimulatorUI ui;

	/**
	 * Creates a controller for the given user interface.
	 *
	 * @param ui the user interface this controller talks to
	 */
	public Controller(ISimulatorUI ui) {
		this.ui = ui;
	}

	/* Engine control: */

	/**
	 * Starts a new simulation run in a new engine thread, with the settings read from the UI.
	 * A new {@link MyEngine} is created for every run, because a thread can be started only once.
	 */
	@Override
	public void startSimulation() {
		engine = new MyEngine(this,  ui.getParams()); // new Engine thread is created for every simulation
		engine.setSimulationTime(ui.getTime());
		engine.setDelay(ui.getDelay());
		ui.getVisualisation().clearDisplay();
		((Thread) engine).start();
		//((Thread)engine).run(); // Never like this, why?
	}

	/**
	 * Slows the run down: the delay between events grows by 10 % (at least 1 ms).
	 * Does nothing if no run has been started.
	 */
	@Override
	public void decreaseSpeed() {
		if (engine == null) return;
		long d = engine.getDelay();
		engine.setDelay(Math.max(d + 1, (long)(d * 1.10)));
	}

	/**
	 * Speeds the run up: the delay between events shrinks by 10 %.
	 * Does nothing if no run has been started.
	 */
	@Override
	public void increaseSpeed() {
		if (engine == null) return;
		engine.setDelay((long)(engine.getDelay() * 0.9));
	}

	/**
	 * {@inheritDoc}
	 *
	 * @return the delay in milliseconds, or 0 if no run has been started
	 */
	@Override
	public long getCurrentDelay() {
		return engine == null ? 0 : engine.getDelay();
	}

	/**
	 * Sets the delay to 0, so the rest of the run is computed at once.
	 * Does nothing if no run has been started.
	 */
	@Override
	public void skipToEnd() {
		if (engine == null) return;
		engine.setDelay(0);
	}

	/* Simulation results passing to the UI
	 * Because FX-UI updates come from engine thread, they need to be directed to the JavaFX thread
	 */

	/** {@inheritDoc} Passed to the JavaFX thread. */
	@Override
	public void visualiseCustomer() {
		Platform.runLater(() -> ui.getVisualisation().newCustomer());
	}

	/** {@inheritDoc} Passed to the JavaFX thread. */
	@Override
	public void updateRoom(ServicePointType room, Patient inService, List<Patient> waiting,
                       double busy, int served, double avgWait) {
    	Platform.runLater(() -> ui.updateRoom(room, inService, waiting, busy, served, avgWait));
	}

	/** {@inheritDoc} Passed to the JavaFX thread. */
	@Override
	public void updateRunningProgressSection(double time, int arrived, int inside, int finished) {
		Platform.runLater(() -> ui.updateRunningProgressSection(time, arrived, inside, finished));
	}

	/** {@inheritDoc} Passed to the JavaFX thread. */
	@Override
	public void showReasons(int checkUp, int cleaning, int pain){
		Platform.runLater(() -> ui.showReasons(checkUp, cleaning, pain));
	}

	/** {@inheritDoc} Passed to the JavaFX thread. */
	@Override
	public void showServicePointsTable(List<ServicePoint> servicePointsValues,  double totalTime) {
		Platform.runLater(() -> ui.showServicePointsTable(servicePointsValues, totalTime));
	}

	/** {@inheritDoc} Passed to the JavaFX thread. */
	@Override
	public void showTimeStats(int arrivedCount, int finishedCount, double totalWaitingTime, double totalTimeInClinic, double lastDepartureTime, double closingTime) {
		Platform.runLater(() -> ui.showTimeStats(arrivedCount, finishedCount, totalWaitingTime, totalTimeInClinic, lastDepartureTime, closingTime));
	}

	/**
	 * {@inheritDoc}
	 * The call is queued after the results above, so they are filled in before the screen changes.
	 */
	@Override
	public void simulationEnded() {
		// runLater keeps the order: the results above are filled in before the screen changes
		Platform.runLater(() -> ui.showResultsScreen());
	}
}
