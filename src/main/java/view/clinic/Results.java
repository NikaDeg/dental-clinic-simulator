package view.clinic;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import simu.model.ServicePoint;
import simu.model.ServicePointType;
import view.clinic.ToothIcon;

/**
 * The results part of the Results screen: the headline, the time statistics,
 * the finished patients by visit reason (as rows of teeth), and the service point table.
 * The layout is in /fxml/Results.fxml.
 */
public class Results extends VBox {
    /** Headline, last patient text, average wait and average time in the clinic. */
    @FXML private Label headline, lastPatient, avgWait, avgTimeInClinic;
    /** Place for a picture next to the results. */
    @FXML private StackPane creatureSlot;
    /** Finished patients by visit reason, and the service point table. */
    @FXML private GridPane reasonTable, servicePointTable;

    /**
     * Builds this view from an FXML file whose root is {@code <fx:root>}.
     *
     * @param path resource path of the FXML file
     * @throws IllegalStateException if the file cannot be loaded
     */
    protected void loadFxml(String path) {
        FXMLLoader loader = new FXMLLoader(ClinicPlan.class.getResource(path));
        loader.setRoot(this);
        loader.setController(this);
        loader.setClassLoader(ClinicPlan.class.getClassLoader());
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load " + path, e);
        }
    }

    /** Loads {@code /fxml/Results.fxml} and shows empty results (all zero). */
    public Results(){
        loadFxml("/fxml/Results.fxml");
        setReasonTable(0, 0, 0);
        setServicePointsTable(java.util.Collections.emptyList(), 0);
        setTimeStats(0, 0, 0, 0, 0, 0);
    }

    /**
     * Shows the finished patients by visit reason: a number and a row of teeth for each reason.
     *
     * @param checkUp  finished check-up patients
     * @param cleaning finished cleaning patients
     * @param pain     finished tooth pain patients
     */
    public void setReasonTable(int checkUp, int cleaning, int pain) {
        Label checkUpLabel = new Label(String.valueOf(checkUp) + " check-up");
        Label cleaningLabel = new Label(String.valueOf(cleaning) + " cleaning");
        Label painLabel = new Label(String.valueOf(pain) + " tooth pain");

        reasonTable.getChildren().clear();

        reasonTable.addColumn(0, checkUpLabel, cleaningLabel, painLabel);
        reasonTable.add(addTeeth(checkUp, 0, "#FBF6E6"), 1, 0);
        reasonTable.add(addTeeth(cleaning, 0, "#9CC3CC"), 1, 1);
        reasonTable.add(addTeeth(pain, 0, "#D9614C"), 1, 2);

    }

    /**
     * Makes a row of teeth.
     *
     * @param count how many teeth
     * @param row   not used
     * @param color colour of the crowns
     * @return the row of teeth
     */
    private FlowPane addTeeth(int count, int row, String color) {
        FlowPane teeth = new FlowPane(6, 6);
        for (int i = 1; i <= count; i++) {
             teeth.getChildren().add(new ToothIcon(color, 1.125));
        }
        return teeth;
    }

    /**
     * Fills the service point table, the busiest first: name, busy bar, served,
     * average wait and longest queue. The header row stays; the old rows are removed.
     *
     * @param servicePointsValues the service points (the list is sorted in place)
     * @param totalTime           how long the clinic was open, used for the utilization
     */
    public void setServicePointsTable(List<ServicePoint> servicePointsValues, double totalTime) {
        servicePointTable.getChildren().removeIf(n -> {
            Integer r = GridPane.getRowIndex(n);
            return r != null && r > 0;
        });

        servicePointsValues.sort(Comparator.comparingDouble((ServicePoint p) -> p.getUtilization(totalTime)).reversed());

        DecimalFormat one = new DecimalFormat("#0.0");
        int row = 1;

        for (ServicePoint p : servicePointsValues) {
            double util = p.getUtilization(totalTime);

            Region line = new Region();
            line.getStyleClass().add("sp-row-line");
            servicePointTable.add(line, 0, row, 5, 1);

            ProgressBar bar = new ProgressBar(util);
            bar.getStyleClass().add("busy-bar");
            bar.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(bar, Priority.ALWAYS);
            Label pct = new Label(Math.round(util * 100) + "%");
            pct.getStyleClass().add("sp-busy-value");
            HBox busy = new HBox(8, bar, pct);
            busy.getStyleClass().addAll("sp-cell", "sp-busy");

            // exact columns: addRow would start after the line, which already fills columns 0-4
            servicePointTable.add(cell(p.getName(), "sp-name"), 0, row);
            servicePointTable.add(busy, 1, row);
            servicePointTable.add(cell(String.valueOf(p.getServed())), 2, row);
            servicePointTable.add(cell(one.format(p.getAverageWaitingTime()) + " min"), 3, row);
            servicePointTable.add(cell(String.valueOf(p.getMaxQueueLength())), 4, row);

            row++;
        }
    }

    /**
     * Makes one table cell that is never shortened to "...".
     *
     * @param text         the text
     * @param extraClasses more CSS style classes
     * @return the cell label
     */
    private Label cell(String text, String... extraClasses) {
        Label l = new Label(text);
        l.getStyleClass().add("sp-cell");
        l.getStyleClass().addAll(extraClasses);
        l.setMinWidth(Region.USE_PREF_SIZE); // never shorten to "..."
        return l;
    }

    /**
     * Shows the headline, when the last patient left, and the averages per finished patient.
     *
     * @param arrivedCount      patients that arrived
     * @param finishedCount     patients that finished their visit
     * @param totalWaitingTime  waiting time of all finished patients together, in minutes
     * @param totalTimeInClinic time in the clinic of all finished patients together, in minutes
     * @param lastDepartureTime when the last patient left, in minutes
     * @param closingTime       when the clinic closed to new patients, in minutes
     */
    public void setTimeStats(int arrivedCount, int finishedCount, double totalWaitingTime,
                             double totalTimeInClinic, double lastDepartureTime, double closingTime) {
        DecimalFormat one = new DecimalFormat("#0.0");

        headline.setText(arrivedCount + " ARRIVED, " + finishedCount + " FINISHED");

        if (finishedCount == 0) {
            lastPatient.setText("No patient finished their visit.");
        } else {
            double overtime = lastDepartureTime - closingTime;
            lastPatient.setText("The last patient left at " + one.format(lastDepartureTime) + " min, "
                    + (overtime > 0
                        ? one.format(overtime) + " min after the clinic closed to new patients."
                        : "before the clinic closed to new patients."));
        }

        // no patients finished: show 0.0 instead of NaN (0 / 0)
        avgWait.setText(one.format(finishedCount > 0 ? totalWaitingTime / finishedCount : 0));
        avgTimeInClinic.setText(one.format(finishedCount > 0 ? totalTimeInClinic / finishedCount : 0));
    }
}
