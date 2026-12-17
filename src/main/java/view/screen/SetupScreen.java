package view.screen;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import view.clinic.ClinicPlanSetup;
import view.frame.IllustratedFrame;
import view.sidebar.SidebarStart;
import view.theme.Assets;

/**
 * The whole Set up screen: the sidebar on the left, and on the right the heading,
 * a short text and the clinic plan. The layout is in /fxml/SetupScreenStart.fxml;
 * this class loads it and wires it up.
 */
public class SetupScreen extends BorderPane {

    // filled in by FXMLLoader from the fx:id attributes in the FXML
    /** The sidebar with the settings and the Start button. */
    @FXML private SidebarStart sidebar;
    /** The heading. */
    @FXML private Label title;
    /** The illustrated frame around the clinic plan. */
    @FXML private IllustratedFrame frame;
    /** The clinic plan with the service time fields. */
    @FXML private ClinicPlanSetup plan;

    /**
     * Loads the screen from {@code /fxml/SetupScreenStart.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public SetupScreen() {
        FXMLLoader loader = new FXMLLoader(SetupScreen.class.getResource("/fxml/SetupScreenStart.fxml"));
        loader.setRoot(this);       // <fx:root> becomes this BorderPane
        loader.setController(this); // @FXML fields above get filled in
        loader.setClassLoader(SetupScreen.class.getClassLoader()); // find our own classes, also in Scene Builder
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load SetupScreenStart.fxml", e);
        }
    }

    /** Called by FXMLLoader once all @FXML fields are set. */
    @FXML
    private void initialize() {
        title.setText(Assets.spaced(title.getText()));
    }

    /** {@return the sidebar with the settings and the Start button} */
    public SidebarStart getSidebar() {
        return sidebar;
    }

    /** {@return the illustrated frame around the clinic plan} */
    public IllustratedFrame getFrame() {
        return frame;
    }

    /** {@return the clinic plan with the service time fields} */
    public ClinicPlanSetup getPlan() {
        return plan;
    }
}
