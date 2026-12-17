package view.clinic;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 * The clinic plan on the Set up screen: every room gets its Mean and Variance fields.
 * The layout is in /fxml/ClinicPlanStart.fxml.
 */
public class ClinicPlanSetup extends ClinicPlan {

    // filled in by FXMLLoader from the fx:id attributes (no "= new TextField()" here,
    // or it would replace the fields from the FXML)
    /** X-ray service time: mean. */
    @FXML private TextField xrayMean;
    /** X-ray service time: variance. */
    @FXML private TextField xrayVariance;
    /** Dentist service time: mean. */
    @FXML private TextField dentistMean;
    /** Dentist service time: variance. */
    @FXML private TextField dentistVariance;
    /** Hygienist service time: mean. */
    @FXML private TextField hygienistMean;
    /** Hygienist service time: variance. */
    @FXML private TextField hygienistVariance;
    /** Reception check-in time: mean. */
    @FXML private TextField checkInMean;
    /** Reception check-in time: variance. */
    @FXML private TextField checkInVariance;
    /** Reception payment time: mean. */
    @FXML private TextField paymentMean;
    /** Reception payment time: variance. */
    @FXML private TextField paymentVariance;

    /**
     * Loads the plan from {@code /fxml/ClinicPlanStart.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public ClinicPlanSetup() {
        loadFxml("/fxml/ClinicPlanStart.fxml");
    }

    /** {@return the X-ray mean field} */
    public TextField getXrayMean() { return xrayMean; }
    /** {@return the X-ray variance field} */
    public TextField getXrayVariance() { return xrayVariance; }
    /** {@return the dentist mean field} */
    public TextField getDentistMean() { return dentistMean; }
    /** {@return the dentist variance field} */
    public TextField getDentistVariance() { return dentistVariance; }
    /** {@return the hygienist mean field} */
    public TextField getHygienistMean() { return hygienistMean; }
    /** {@return the hygienist variance field} */
    public TextField getHygienistVariance() { return hygienistVariance; }
    /** {@return the reception check-in mean field} */
    public TextField getCheckInMean() { return checkInMean; }
    /** {@return the reception check-in variance field} */
    public TextField getCheckInVariance() { return checkInVariance; }
    /** {@return the reception payment mean field} */
    public TextField getPaymentMean() { return paymentMean; }
    /** {@return the reception payment variance field} */
    public TextField getPaymentVariance() { return paymentVariance; }
}
