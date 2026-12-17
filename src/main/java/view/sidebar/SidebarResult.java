package view.sidebar;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * The sidebar of the Results screen: the settings of the finished run, and the
 * buttons "back to the settings" and "run again". The layout is in /fxml/SideBarResult.fxml.
 */
public class SidebarResult extends VBox{
    /** The settings of the run, shown as text. */
    @FXML private Label simuTime, arrivalInt, checkUp, toothPain, cleaning;
    /** Back to the Set up screen, and run again with the same settings. */
    @FXML private Button settingsButton, runButton;

    /**
     * Loads the sidebar from {@code /fxml/SideBarResult.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public SidebarResult() {
        FXMLLoader loader = new FXMLLoader(SidebarResult.class.getResource("/fxml/SideBarResult.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        loader.setClassLoader(SidebarResult.class.getClassLoader()); // finds ToothIcon, also in Scene Builder
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load SidebarResult.fxml", e);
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


    /** {@return the check-up share label} */
    public Label getCheckUp() { return checkUp; }
    /** {@return the tooth pain share label} */
    public Label getToothPain() { return toothPain; }
    /** {@return the cleaning share label} */
    public Label getCleaning() { return cleaning; }

    /** {@return the button that goes back to the Set up screen} */
    public Button getSettingsButton(){
        return settingsButton;
    }

    /** {@return the button that runs again with the same settings} */
    public Button getRunButton(){
        return runButton;
    }
}
