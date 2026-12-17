package simu.model;

/**
 * What the screen needs to know about one patient: their number and why they came.
 * A small, unchangeable copy, so the UI thread never touches the engine's Customer objects.
 *
 * @param id     the patient number
 * @param reason why the patient came
 */
public record Patient(int id, VisitReason reason) {

    /**
     * Makes a copy of a customer for the UI.
     *
     * @param c the customer of the engine
     * @return the patient number and visit reason of the customer
     */
    public static Patient of(Customer c) {
        return new Patient(c.getId(), c.getReason());
    }
}
