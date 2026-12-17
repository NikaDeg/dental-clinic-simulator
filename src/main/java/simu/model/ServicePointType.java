package simu.model;

/**
 * The service points (rooms) of the dental clinic.
 */
public enum ServicePointType {
    /** Check-in when the patient arrives, and payment before they leave. */
    RECEPTION,
    /** The X-ray room, for tooth pain patients. */
    XRAY,
    /** The dentist, for tooth pain and check-up patients. */
    DENTIST,
    /** The hygienist, for cleaning patients. */
    HYGIENIST;
}
