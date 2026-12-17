package view;

/**
 * The part of the UI that shows a run while it goes on.
 */
public interface IVisualisation {
	/** Clears the display when a new run starts: everything back to zero. */
	public void clearDisplay();

	/** A new patient has arrived. */
	public void newCustomer();
}

