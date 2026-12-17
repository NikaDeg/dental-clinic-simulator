package view.clinic;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

/**
 * What every clinic plan has: the rooms and the corridor.
 * The look of each plan is in its own FXML file (for example /fxml/ClinicPlanStart.fxml);
 * a subclass calls {@link #loadFxml(String)} in its constructor.
 * <pre>
 *   row 0:  X-ray room | Dentist | Hygienist
 *   row 1:  corridor (all 3 columns)
 *   row 2:  Entrance   | Reception (2 columns)
 * </pre>
 */
public abstract class ClinicPlan extends GridPane {

    /** For subclasses; they load their own FXML in their constructor. */
    protected ClinicPlan() {
    }

    // filled in by FXMLLoader from fx:id="xray" and so on
    /** The X-ray room. */
    @FXML protected Room xray;
    /** The dentist's room. */
    @FXML protected Room dentist;
    /** The hygienist's room. */
    @FXML protected Room hygienist;
    /** The reception. */
    @FXML protected Room reception;
    /** The corridor between the rooms. */
    @FXML protected VBox corridor;

    /**
     * Builds the plan from an FXML file whose root is {@code <fx:root type="javafx.scene.layout.GridPane">}.
     *
     * @param path resource path of the FXML file
     * @throws IllegalStateException if the file cannot be loaded
     */
    protected void loadFxml(String path) {
        FXMLLoader loader = new FXMLLoader(ClinicPlan.class.getResource(path));
        loader.setRoot(this);       // <fx:root> becomes this GridPane
        loader.setController(this); // @FXML fields here and in the subclass get filled in
        // find <Room> and our other classes where this class came from;
        // needed in Scene Builder, which loads our classes from its library JAR
        loader.setClassLoader(ClinicPlan.class.getClassLoader());
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load " + path, e);
        }
    }

    /**
     * The corridor, where the route lines (Set up) or the walking patients (Running) go.
     *
     * @return the corridor
     */
    public VBox getCorridor() {
        return corridor;
    }
}
