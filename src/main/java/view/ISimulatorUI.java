package view;

import java.util.List;

import simu.model.ServicePoint;
import simu.model.ServicePointType;
import simu.model.Patient;
import simu.model.SimulationParams;


/**
 * The user interface as seen by the controller.
 * <p>
 * The controller reads the settings of a run from it, and gives it the results that
 * the engine produces. All the {@code show...} and {@code update...} methods are called
 * on the JavaFX application thread.
 */
public interface ISimulatorUI {
	// The Controller needs input which is passed to the Engine

	/**
	 * Gives the simulation time from the Set up screen (when the clinic closes to new patients).
	 *
	 * @return the simulation time, in minutes
	 */
	public double getTime();

	/**
	 * Gives the delay from the Set up screen.
	 *
	 * @return the delay between events, in milliseconds
	 */
	public long getDelay();
	
	// Controller gives Engine produced results to the UI

	/**
	 * Shows the current state of one room on the Running screen.
	 *
	 * @param room      which room
	 * @param inService the patient in service now, or {@code null} if the room is free
	 * @param waiting   the patients waiting in line, first in line first
	 * @param busy      share of the time the room has been in use, 0.0 to 1.0
	 * @param served    how many patients the room has served
	 * @param avgWait   average waiting time in the room's queue, in minutes
	 */
	public void updateRoom(ServicePointType room, Patient inService, List<Patient> waiting,
                       double busy, int served, double avgWait);

	/**
	 * Updates the top of the Running screen: the clock, the counts and the day bar.
	 *
	 * @param time     the simulation clock, in minutes
	 * @param arrived  patients arrived so far
	 * @param inside   patients in the clinic now
	 * @param finished patients that have left the clinic
	 */
	public void updateRunningProgressSection(double time, int arrived, int inside, int finished);

	/**
	 * Shows on the Results screen how many finished patients came for each reason.
	 *
	 * @param checkUp  finished check-up patients
	 * @param cleaning finished cleaning patients
	 * @param pain     finished tooth pain patients
	 */
	public void showReasons(int checkUp, int cleaning, int pain);

	/**
	 * Shows the service point table on the Results screen.
	 *
	 * @param servicePointsValues every service point of the run
	 * @param totalTime           how long the clinic was open, used for the utilization, in minutes
	 */
	public void showServicePointsTable(List<ServicePoint> servicePointsValues,  double totalTime);

	/**
	 * Shows the time statistics on the Results screen.
	 *
	 * @param arrivedCount      patients that arrived
	 * @param finishedCount     patients that finished their visit
	 * @param totalWaitingTime  waiting time of all finished patients together, in minutes
	 * @param totalTimeInClinic time in the clinic of all finished patients together, in minutes
	 * @param lastDepartureTime when the last patient left, in minutes
	 * @param closingTime       when the clinic closed to new patients, in minutes
	 */
	public void showTimeStats(int arrivedCount, int finishedCount, double totalWaitingTime, double totalTimeInClinic, double lastDepartureTime, double closingTime);

	/** Changes to the Results screen when the run is over. */
	public void showResultsScreen();
	
	
	// Controller requires

	/**
	 * Gives the part of the UI that follows the run.
	 *
	 * @return the visualisation of the Running screen
	 */
	public IVisualisation getVisualisation();

	/**
	 * Reads every setting of the Set up screen.
	 *
	 * @return the settings of the next run
	 */
	public SimulationParams getParams();
}
