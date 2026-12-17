package simu.framework;

/**
 * Simple diagnostic output to the console, with levels.
 * <p>
 * Only messages at the set trace level or higher are printed.
 * Set the level with {@link #setTraceLevel(Level)} before the first message.
 */
public class Trace {
	/** Not used: the class has only static methods. */
	private Trace() {
	}

	/** How important a message is: information, warning or error. */
	public enum Level {
		/** Information. */
		INFO,
		/** Warning. */
		WAR,
		/** Error. */
		ERR
	}

	/** The lowest level that is printed. */
	private static Level traceLevel;

	/**
	 * Sets the lowest level that is printed.
	 *
	 * @param lvl the trace level
	 */
	public static void setTraceLevel(Level lvl){
		traceLevel = lvl;
	}

	/**
	 * Prints a message if its level is the trace level or higher.
	 *
	 * @param lvl the level of the message
	 * @param txt the message
	 */
	public static void out(Level lvl, String txt){
		if (lvl.ordinal() >= traceLevel.ordinal()){
			System.out.println(txt);
		}
	}
}
