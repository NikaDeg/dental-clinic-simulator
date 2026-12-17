package controller;

import java.util.List;
import java.util.Map;

import simu.model.ServicePoint;
import simu.model.ServicePointType;
import simu.model.Patient;

/* interface for the engine */
/**
 * The controller as seen by the simulation engine (Model to View).
 * <p>
 * The engine calls these methods from its own thread to send what happens in the
 * simulation to the user interface.
 */
public interface IControllerMtoV {

	/** A new patient has arrived at the clinic. */
	public void visualiseCustomer();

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
	void updateRoom(ServicePointType room, Patient inService, List<Patient> waiting,
                double busy, int served, double avgWait);

	/**
	 * Updates the top of the Running screen: the clock, the counts and the day bar.
	 *
	 * @param time     the simulation clock, in minutes
	 * @param arrived  patients arrived so far
	 * @param inside   patients in the clinic now
	 * @param finished patients that have left the clinic
	 */
	void updateRunningProgressSection(double time, int arrived, int inside, int finished);

	/**
	 * Shows how many finished patients came for each visit reason.
	 *
	 * @param checkUp  finished check-up patients
	 * @param cleaning finished cleaning patients
	 * @param pain     finished tooth pain patients
	 */
	void showReasons(int checkUp, int cleaning, int pain);

	/**
	 * Shows the results table of the service points.
	 *
	 * @param servicePointsValues every service point of the run
	 * @param totalTime           how long the clinic was open, used for the utilization, in minutes
	 */
	void showServicePointsTable(List<ServicePoint> servicePointsValues,  double totalTime);

	/**
	 * Shows the time statistics of the finished run.
	 *
	 * @param arrivedCount      patients that arrived
	 * @param finishedCount     patients that finished their visit
	 * @param totalWaitingTime  waiting time of all finished patients together, in minutes
	 * @param totalTimeInClinic time in the clinic of all finished patients together, in minutes
	 * @param lastDepartureTime when the last patient left, in minutes
	 * @param closingTime       when the clinic closed to new patients, in minutes
	 */
	void showTimeStats(int arrivedCount, int finishedCount, double totalWaitingTime, double totalTimeInClinic, double lastDepartureTime, double closingTime);

	/** The run is over and every result has been sent: the UI can show the Results screen. */
	void simulationEnded();

}

