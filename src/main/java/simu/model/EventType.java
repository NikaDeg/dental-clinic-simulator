package simu.model;

import simu.framework.IEventType;

/**
 * The B events of the dental clinic model: a new arrival, or a service that ends.
 */
public enum EventType implements IEventType {
	/** A new patient arrives at the clinic. */
	ARRIVAL,
	/** A patient is done at the reception (check-in or payment). */
	DEP_RECEPTION,
	/** A patient is done in the X-ray room. */
	DEP_XRAY,
	/** A patient is done at the dentist. */
	DEP_DENTIST,
	/** A patient is done at the hygienist. */
	DEP_HYGIENIST;
}
