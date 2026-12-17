package view.sidebar;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * The sidebar of the Running screen: the settings of the run and the speed buttons
 * (slower, faster, skip to the end). The layout is in /fxml/SideBarRunning.fxml.
 */
public class SidebarRunning extends VBox{
    /** Simulation time, new patient interval and the current delay, shown as text. */
    @FXML private Label simuTime, arrivalInt, delay;
    /** Slower, faster, and skip to the end. */
    @FXML private Button slowButton, speedUpButton, skipButton;
    /** The visit reason shares, shown as text. */
    @FXML private Label checkUp, toothPain, cleaning;

    /**
     * Loads the sidebar from {@code /fxml/SideBarRunning.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public SidebarRunning() {
        FXMLLoader loader = new FXMLLoader(SidebarRunning.class.getResource("/fxml/SideBarRunning.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        loader.setClassLoader(SidebarRunning.class.getClassLoader()); // finds ToothIcon, also in Scene Builder
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load SideBarRunning.fxml", e);
        }
    }

    /** {@return the simulation time label} */
    public Label getSimuTime(){
        return simuTime;
    }

    /** {@return the new patient interval label} */
    public Label getArrivalInt(){
        return arrivalInt;
    }

    /** {@return the current delay label} */
    public Label getDelay(){
        return delay;
    }

    /** {@return the check-up share label} */
    public Label getCheckUp(){
        return checkUp;
    }

    /** {@return the tooth pain share label} */
    public Label getToothPain(){
        return toothPain;
    }

    /** {@return the cleaning share label} */
    public Label getCleaning(){
        return cleaning;
    }

    /** {@return the button that slows the run down} */
    public Button getSlowButton(){
        return slowButton;
    }

    /** {@return the button that speeds the run up} */
    public Button getSpeedUpButton(){
        return speedUpButton;
    }
    /** {@return the button that skips to the end of the run} */
    public Button getSkipButton(){
        return skipButton;
    }
}
