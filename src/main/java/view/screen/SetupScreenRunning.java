package view.screen;

import java.io.IOException;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import simu.model.ServicePointType;
import simu.model.VisitReason;
import view.IVisualisation;
import view.clinic.ClinicPlanRunning;
import view.clinic.ToothIcon;
import view.frame.IllustratedFrame;
import view.sidebar.SidebarRunning;
import javafx.scene.layout.StackPane;
//import view.theme.Assets;
import view.theme.SmoothProgress;

/**
 * The whole Running screen: the sidebar on the left (settings and speed buttons), and on
 * the right the clock, the counts, the day bar and the clinic plan in its illustrated frame.
 * The layout is in /fxml/SetupScreenRunning.fxml; this class loads it and wires it up.
 * <p>
 * It is the {@link IVisualisation} of the UI, and it tells the frame what happens,
 * so the frame can move with the simulation.
 */
public class SetupScreenRunning extends BorderPane implements IVisualisation {
     /** Patients arrived in this run. */
     private int arrivedCount = 0;

    // the last snapshot, so the frame can see what changed
    /** Arrived count of the last snapshot. */
    private int lastArrived = 0;
    /** Finished count of the last snapshot. */
    private int lastFinished = 0;
    /** How many patients wait in each room, from the last snapshots. */
    private final Map<ServicePointType, Integer> waitingByRoom = new EnumMap<>(ServicePointType.class);

      /** Called by the controller when a simulation starts: everything back to zero. */
    @Override
    public void clearDisplay() {
        arrivedCount = 0;
        clock.setText("0");
        arrived.setText("0");
        inside.setText("0");
        finished.setText("0");
        SmoothProgress.set(dayBar, 0);   // new run: jump back to the start, no animation
        // the rooms: empty seats, "No one waiting", 0% busy
        plan.showXray(0, 0, 0);      plan.showXraySeat(null);      plan.showXrayQueue(List.of());
        plan.showDentist(0, 0, 0);   plan.showDentistSeat(null);   plan.showDentistQueue(List.of());
        plan.showHygienist(0, 0, 0); plan.showHygienistSeat(null); plan.showHygienistQueue(List.of());
        plan.showReception(0, 0, 0); plan.showReceptionSeat(null); plan.showReceptionQueue(List.of());

        // the frame wakes up
        lastArrived = 0;
        lastFinished = 0;
        waitingByRoom.clear();
        frame.wake();
    }

    /**
     * Each snapshot: the moon hops when more patients arrived, coins fly when more finished.
     * Compares with the last snapshot, so the engine does not need to tell us.
     *
     * @param arrived  patients arrived so far
     * @param finished patients that have left so far
     */
    public void followCounts(int arrived, int finished) {
        if (arrived > lastArrived) {
            frame.patientEntered();
        }
        if (finished > lastFinished) {
            frame.patientPaid();
        }
        lastArrived = arrived;
        lastFinished = finished;
    }

    /**
     * A room's queue changed: the more patients wait in all rooms together, the faster the frame moves.
     *
     * @param room    the room
     * @param waiting how many patients wait in that room
     */
    public void followQueue(ServicePointType room, int waiting) {
        waitingByRoom.put(room, waiting);
        int total = 0;
        for (int n : waitingByRoom.values()) {
            total += n;
        }
        frame.setWaiting(total);
    }

    /** The run is over: the frame slows down and stops, looking like before Start. */
    public void settleFrame() {
        frame.settle();
    }

    /** Called by the controller each time a patient arrives. */
    @Override
    public void newCustomer() {
        arrivedCount++;
        arrived.setText(String.valueOf(arrivedCount));
    }
    
    // filled in by FXMLLoader from the fx:id attributes in the FXML
    /** The sidebar with the settings and the speed buttons. */
    @FXML private SidebarRunning sidebar;
    /** The clock, its "of N min" text, and the arrived, inside and finished counts. */
    @FXML private Label clock, clockOf, arrived, inside, finished;
    /** The illustrated frame around the clinic plan. */
    @FXML private IllustratedFrame frame;
    /** The clinic plan with the rooms, seats and queues. */
    @FXML private ClinicPlanRunning plan;
    /** How much of the opening time has passed. */
    @FXML private ProgressBar dayBar;

    /**
     * Loads the screen from {@code /fxml/SetupScreenRunning.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public SetupScreenRunning() {
        FXMLLoader loader = new FXMLLoader(SetupScreenRunning.class.getResource("/fxml/SetupScreenRunning.fxml"));
        loader.setRoot(this);       // <fx:root> becomes this BorderPane
        loader.setController(this); // @FXML fields above get filled in
        loader.setClassLoader(SetupScreenRunning.class.getClassLoader()); // find our own classes, also in Scene Builder
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load SetupScreenRunningStart.fxml", e);
        }
    }

    /**
     * Moves the day bar smoothly to the share of the opening time that has passed.
     *
     * @param dayBar    the progress bar
     * @param time      the simulation clock
     * @param totalTime the simulation time (closing time)
     */
    public void showDayProgress(ProgressBar dayBar, double time, double totalTime) {
        SmoothProgress.animateTo(dayBar, totalTime > 0 ? time / totalTime : 0);
    }

    /** {@return the clock label (simulation minutes)} */
    public Label getClock() { return clock; }
    /** {@return the "of N min" label next to the clock} */
    public Label getClockOf() { return clockOf; } 
    /** {@return the arrived count label} */
    public Label getArrived(){ return arrived; }
    /** {@return the "in the clinic now" count label} */
    public Label getInside(){ return inside; }
    /** {@return the finished count label} */
    public Label getFinished(){ return finished; }
    /** {@return the day bar} */
    public ProgressBar getDayBar(){ return dayBar; }
    /** {@return the sidebar with the settings and the speed buttons} */
    public SidebarRunning getSidebar() { return sidebar; }
    /** {@return the illustrated frame around the clinic plan} */
    public IllustratedFrame getFrame() { return frame; }
    /** {@return the clinic plan with the rooms, seats and queues} */
    public ClinicPlanRunning getPlan() { return plan; }
}
