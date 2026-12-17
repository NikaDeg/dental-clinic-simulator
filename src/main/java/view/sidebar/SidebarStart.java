package view.sidebar;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;


/**
 * The sidebar of the Set up screen: the settings and the Start button.
 */
public class SidebarStart extends VBox {

    /** The setting fields: simulation time, delay, new patient interval, check-up and tooth pain shares. */
    @FXML
    private TextField simuTime, simuDelay, simuArrivalInt, checkUp, toothPain;
    /** The computed cleaning share, and the error message. */
    @FXML
    private Label cleaning, errorLabel;
    /** Starts the run. */
    @FXML
    private Button startButton;

    /**
     * Loads the sidebar from {@code /fxml/SideBarStart.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public SidebarStart() {
        FXMLLoader loader = new FXMLLoader(SidebarStart.class.getResource("/fxml/SideBarStart.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        loader.setClassLoader(SidebarStart.class.getClassLoader()); // finds ToothIcon, also in Scene Builder
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load SideBarStart.fxml", e);
        }
    }

    /** {@return the simulation time field (minutes)} */
    public TextField getSimuTime() {
        return simuTime;
    }

    /** {@return the delay field (milliseconds)} */
    public TextField getSimuDelay() {
        return simuDelay;
    }

    /** {@return the new patient interval field (minutes)} */
    public TextField getSimuArrivalInt() {
        return simuArrivalInt;
    }

    /** {@return the check-up share field (percent)} */
    public TextField getCheckUp() {
        return checkUp;
    }

    /** {@return the tooth pain share field (percent)} */
    public TextField getToothPain() {
        return toothPain;
    }

    /** {@return the cleaning share label (what is left of 100 %)} */
    public Label getCleaning() {
        return cleaning;
    }

    /** {@return the label that shows what is wrong with the settings} */
    public Label getErrorLabel() { return errorLabel; }

    /** {@return the Start button} */
    public Button getStartButton() {
        return startButton;
    }
}
