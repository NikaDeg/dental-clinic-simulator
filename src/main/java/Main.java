import view.SimulatorGUI;

/* to install JavaFX (adapted from https://openjfx.io/openjfx-docs/):
 *	- Open Module Settings
 * 		- Libraries, add
 *			- from Maven openjfx.javafx.fxml:19.0.2 (this includes all necessary other JavaFX libraries)
 *	- Run Configuration Edit
 *		- Modify Options/Add VM options
 *			- --module-path "lib" --add-modules javafx.controls,javafx.fxml
 */

/**
 * Entry point of the dental clinic simulator.
 * <p>
 * Starts the JavaFX user interface {@link SimulatorGUI}. Run it with {@code mvn}
 * (the default goal is {@code javafx:run}) or straight from the IDE.
 */
public class Main { // Simulator using Java FX

	/** Not used: the class only holds {@link #main(String[])}. */
	private Main() {
	}

	/**
	 * Starts the simulator.
	 *
	 * @param args command line arguments, passed on to JavaFX
	 */
	public static void main(String args[]) {
		SimulatorGUI.main(args);
	}
}
