package view.clinic;

import java.util.List;

import java.util.ArrayList;
import java.util.Collections;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import simu.model.Patient;
import simu.model.VisitReason;
import view.theme.SmoothProgress;

/**
 * The clinic plan while the simulation runs: how busy every room is, a seat for the patient
 * in service, and the queue of waiting patients. Every patient is a tooth in the colour of
 * their visit reason, with their patient number on it.
 * The layout is in /fxml/ClinicPlanRunning.fxml.
 * <p>
 * Put it into the frame when the simulation starts: {@code frame.setPlan(new ClinicPlanRunning());}
 */
public class ClinicPlanRunning extends ClinicPlan {

    // filled in by FXMLLoader from the fx:id attributes
    /** The seats, where the patient in service is shown. */
    @FXML private StackPane xraySeat, dentistSeat, hygienistSeat, receptionSeat;
    /** The queues, where the waiting patients are shown. */
    @FXML private HBox xrayQueue, dentistQueue, hygienistQueue, receptionQueue;

    /** How many teeth a queue shows; the rest become one "+N". */
    private static final int MAX_TEETH = 3;

    /** Size of a waiting tooth (big enough for its number on the crown). */
    private static final double QUEUE_TOOTH_SCALE = 1.0;
    /** Size of the tooth on a seat. */
    private static final double SEAT_TOOTH_SCALE = 1.5;
    /** "N% busy" text of every room. */
    @FXML private Label xrayBusy, dentistBusy, hygienistBusy, receptionBusy;
    /** Busy bar of every room. */
    @FXML private ProgressBar xrayBar, dentistBar, hygienistBar, receptionBar;
    /** "N served" text of every room. */
    @FXML private Label xrayServed, dentistServed, hygienistServed, receptionServed;
    /** "N min average wait" text of every room. */
    @FXML private Label xrayAvgWait, dentistAvgWait, hygienistAvgWait, receptionAvgWait;

    /**
     * Loads the plan from {@code /fxml/ClinicPlanRunning.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public ClinicPlanRunning() {
        loadFxml("/fxml/ClinicPlanRunning.fxml");
    }

    /**
     * Shows the statistics of one room.
     *
     * @param busyLabel   the "N% busy" label
     * @param bar         the busy bar
     * @param servedLabel the "N served" label
     * @param waitLabel   the average wait label
     * @param busy        share of the time the room was in use, 0.0 to 1.0
     * @param served      patients served
     * @param avgWait     average waiting time, in minutes
     */
    private static void show(Label busyLabel, ProgressBar bar, Label servedLabel, Label waitLabel,
                             double busy, int served, double avgWait) {
        busyLabel.setText(Math.round(busy * 100) + "% busy");
        SmoothProgress.animateTo(bar, busy);
        servedLabel.setText(served + " served");
        waitLabel.setText(Math.round(avgWait) + " min average wait");
    }


    // colour of each visit reason, the same as in the sidebar
    /**
     * Gives the colour of a visit reason, the same as in the sidebar.
     *
     * @param reason the visit reason
     * @return the colour as a CSS hex code
     */
    private static String toothColor(VisitReason reason) {
        switch (reason) {
            case TOOTH_PAIN: return "#D9614C";
            case CLEANING:   return "#9CC3CC";
            default:         return "#FFFDF3";   // CHECKUP
        }
    }

    /**
     * Empty queue: "No one waiting". Otherwise the first 3 waiting patients as teeth with their
     * patient number, first in line nearest the door, and one "+N" for everyone after them.
     * towardsLeft: the door is on the right (reception), so the line runs to the left: +N  c b a |door.
     *
     * @param queue       the queue box of the room
     * @param waiting     the waiting patients, first in line first
     * @param towardsLeft {@code true} if the line runs to the left
     */
    private static void showQueue(HBox queue, List<Patient> waiting, boolean towardsLeft) {
        if (waiting.isEmpty()) {
            queue.getChildren().setAll(new Label("No one waiting"));
            return;
        }
        List<Node> line = new ArrayList<>();
        int shown = Math.min(waiting.size(), MAX_TEETH);
        for (int i = 0; i < shown; i++) {
            line.add(numberedTooth(waiting.get(i), QUEUE_TOOTH_SCALE));
        }
        if (waiting.size() > MAX_TEETH) {
            Label more = new Label("+" + (waiting.size() - MAX_TEETH));
            more.getStyleClass().add("queue-more");
            line.add(more);
        }
        if (towardsLeft) {
            Collections.reverse(line);
        }
        queue.getChildren().setAll(line);
    }

    /**
     * One patient: a tooth in the colour of the visit reason, with the patient's number on its crown.
     * The same patient keeps the same number in every room, so you can follow them through the clinic.
     *
     * @param patient the patient
     * @param scale   size of the tooth, 1 = normal
     * @return the tooth with the number
     */
    private static Node numberedTooth(Patient patient, double scale) {
        String text = String.valueOf(patient.id());
        Label number = new Label(text);
        number.getStyleClass().add("tooth-number");
        if (scale > QUEUE_TOOTH_SCALE) {
            number.getStyleClass().add("tooth-number-seat");   // the bigger tooth on a seat
        }
        if (text.length() >= 3) {
            number.getStyleClass().add("tooth-number-long");   // 100 and up: a smaller font, so it stays on the crown
        }
        // the crown is the top part of the tooth, its middle about 10 px (times the scale) from the top:
        // centre the digits there, whatever the font size
        StackPane.setAlignment(number, Pos.TOP_CENTER);
        number.heightProperty().addListener((o, old, h) ->
                number.setTranslateY(10.3 * scale - h.doubleValue() / 2 - 1.3));

        StackPane tooth = new StackPane(new ToothIcon(toothColor(patient.reason()), scale), number);
        tooth.setMaxSize(StackPane.USE_PREF_SIZE, StackPane.USE_PREF_SIZE);
        return tooth;
    }

    /**
     * Shows the patient in service on a seat, or empties the seat.
     *
     * @param seat      the seat of the room
     * @param inService the patient in service, or {@code null} for an empty seat
     */
    private static void showSeat(StackPane seat, Patient inService) {
        if (inService == null) {
            seat.getChildren().clear();                                     // empty seat
        } else {
            seat.getChildren().setAll(numberedTooth(inService, SEAT_TOOTH_SCALE));
        }
    }

    
    // busy: 0.0 – 1.0 (share of the time the room was in use), avgWait in minutes
    /**
     * Shows the statistics of the X-ray room.
     *
     * @param busy    share of the time the room was in use, 0.0 to 1.0
     * @param served  patients served
     * @param avgWait average waiting time, in minutes
     */
    public void showXray(double busy, int served, double avgWait) {
        show(xrayBusy, xrayBar, xrayServed, xrayAvgWait, busy, served, avgWait);
    }

    /**
     * Shows the statistics of the dentist's room.
     *
     * @param busy    share of the time the room was in use, 0.0 to 1.0
     * @param served  patients served
     * @param avgWait average waiting time, in minutes
     */
    public void showDentist(double busy, int served, double avgWait) {
        show(dentistBusy, dentistBar, dentistServed, dentistAvgWait, busy, served, avgWait);
    }

    /**
     * Shows the statistics of the hygienist's room.
     *
     * @param busy    share of the time the room was in use, 0.0 to 1.0
     * @param served  patients served
     * @param avgWait average waiting time, in minutes
     */
    public void showHygienist(double busy, int served, double avgWait) {
        show(hygienistBusy, hygienistBar, hygienistServed, hygienistAvgWait, busy, served, avgWait);
    }

    /**
     * Shows the statistics of the reception.
     *
     * @param busy    share of the time the room was in use, 0.0 to 1.0
     * @param served  patients served
     * @param avgWait average waiting time, in minutes
     */
    public void showReception(double busy, int served, double avgWait) {
        show(receptionBusy, receptionBar, receptionServed, receptionAvgWait, busy, served, avgWait);
    }

    /**
     * Shows the patient in service on the seat of the X-ray room.
     *
     * @param inService the patient in the X-ray room, or {@code null} for an empty seat
     */
    public void showXraySeat(Patient inService)      { showSeat(xraySeat, inService); }
    /**
     * Shows the patient in service on the seat of the dentist's room.
     *
     * @param inService the patient at the dentist, or {@code null} for an empty seat
     */
    public void showDentistSeat(Patient inService)   { showSeat(dentistSeat, inService); }
    /**
     * Shows the patient in service on the seat of the hygienist's room.
     *
     * @param inService the patient at the hygienist, or {@code null} for an empty seat
     */
    public void showHygienistSeat(Patient inService) { showSeat(hygienistSeat, inService); }
    /**
     * Shows the patient in service on the seat of the reception.
     *
     * @param inService the patient at the reception, or {@code null} for an empty seat
     */
    public void showReceptionSeat(Patient inService) { showSeat(receptionSeat, inService); }

    /**
     * Shows the queue of the X-ray room.
     *
     * @param waiting the patients waiting for the X-ray room, first in line first
     */
    public void showXrayQueue(List<Patient> waiting)      { showQueue(xrayQueue, waiting, false); }
    /**
     * Shows the queue of the dentist's room.
     *
     * @param waiting the patients waiting for the dentist, first in line first
     */
    public void showDentistQueue(List<Patient> waiting)   { showQueue(dentistQueue, waiting, false); }
    /**
     * Shows the queue of the hygienist's room.
     *
     * @param waiting the patients waiting for the hygienist, first in line first
     */
    public void showHygienistQueue(List<Patient> waiting) { showQueue(hygienistQueue, waiting, false); }
    /**
     * Shows the queue of the reception.
     *
     * @param waiting the patients waiting at the reception, first in line first
     */
    public void showReceptionQueue(List<Patient> waiting) { showQueue(receptionQueue, waiting, true); }

    // The seats: put the patient in service in, for example
    //   getDentistSeat().getChildren().setAll(new ToothIcon("#D9614C", 1));
    // and empty it with getDentistSeat().getChildren().clear();
    /** {@return the seat of the X-ray room} */
    public StackPane getXraySeat() { return xraySeat; }
    /** {@return the seat of the dentist's room} */
    public StackPane getDentistSeat() { return dentistSeat; }
    /** {@return the seat of the hygienist's room} */
    public StackPane getHygienistSeat() { return hygienistSeat; }
    /** {@return the seat of the reception} */
    public StackPane getReceptionSeat() { return receptionSeat; }
}
