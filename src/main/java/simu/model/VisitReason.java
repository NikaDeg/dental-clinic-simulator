package simu.model;
import static simu.model.ServicePointType.*;

/**
 * Why a patient comes to the clinic. The reason decides the route through the clinic.
 */
public enum VisitReason {
    /** Tooth pain: Reception, X-ray, Dentist, Reception. */
    TOOTH_PAIN,
    /** Cleaning: Reception, Hygienist, Reception. */
    CLEANING,
    /** Check-up: Reception, Dentist, Reception. */
    CHECKUP;

    /**
     * Gives the route of a patient with this reason. The first and last stop is always
     * the reception (check-in and payment).
     *
     * @return the service points to visit, in order (a new array every call)
     */
    public ServicePointType[] getRoute() {
        switch (this) {
            case TOOTH_PAIN: return new ServicePointType[]{RECEPTION, XRAY, DENTIST, RECEPTION};
            case CLEANING:   return new ServicePointType[]{RECEPTION, HYGIENIST, RECEPTION};
            default:         return new ServicePointType[]{RECEPTION, DENTIST, RECEPTION}; // CHECKUP
        }
    }
}
