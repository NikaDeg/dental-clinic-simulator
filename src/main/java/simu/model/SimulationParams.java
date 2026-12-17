package simu.model;

/**
 * The settings of one simulation run, as given on the Set up screen.
 * <p>
 * The object cannot be changed after it is made. All times are in minutes.
 */
public class SimulationParams {

    /** Normal distribution: mean and variance (the second argument of eduni Normal). */
    public static class Dist {
        /** The mean of the distribution. */
        private final double mean;
        /** The variance of the distribution. */
        private final double variance;

        /**
         * Creates the settings of a normal distribution.
         *
         * @param mean     the mean
         * @param variance the variance
         */
        public Dist(double mean, double variance) {
            this.mean = mean;
            this.variance = variance;
        }

        /**
         * Gives the mean.
         *
         * @return the mean
         */
        public double mean()     { return mean; }

        /**
         * Gives the variance.
         *
         * @return the variance
         */
        public double variance() { return variance; }
    }

    /** Mean time between two arrivals (exponential distribution). */
    private final double arrivalMean;
    /** Share of check-up patients, 0.0 to 1.0. */
    private final double probCheckup;
    /** Share of tooth pain patients, 0.0 to 1.0. */
    private final double probToothPain;
    /** Service time of check-in at the reception. */
    private final Dist checkIn;
    /** Service time of payment at the reception. */
    private final Dist payment;
    /** Service time in the X-ray room. */
    private final Dist xray;
    /** Service time at the hygienist. */
    private final Dist hygienist;
    /** Service time at the dentist. */
    private final Dist dentist;

    /**
     * Creates the settings of a run.
     *
     * @param arrivalMean   mean time between two arrivals
     * @param probCheckup   share of check-up patients, 0.0 to 1.0
     * @param probToothPain share of tooth pain patients, 0.0 to 1.0 (the rest come for cleaning)
     * @param checkIn       service time of check-in at the reception
     * @param payment       service time of payment at the reception
     * @param xray          service time in the X-ray room
     * @param hygienist     service time at the hygienist
     * @param dentist       service time at the dentist
     */
    public SimulationParams(double arrivalMean, double probCheckup, double probToothPain,
                            Dist checkIn, Dist payment,
                            Dist xray, Dist hygienist, Dist dentist) {
        this.arrivalMean = arrivalMean;
        this.probCheckup = probCheckup;
        this.probToothPain = probToothPain;
        this.checkIn = checkIn;
        this.payment = payment;
        this.xray = xray;
        this.hygienist = hygienist;
        this.dentist = dentist;
    }

    /** {@return mean time between two arrivals} */
    public double arrivalMean()   { return arrivalMean; }
    /** {@return share of check-up patients, 0.0 to 1.0} */
    public double probCheckup()   { return probCheckup; }
    /** {@return share of tooth pain patients, 0.0 to 1.0} */
    public double probToothPain() { return probToothPain; }
    /** {@return service time of check-in at the reception} */
    public Dist checkIn()         { return checkIn; }
    /** {@return service time of payment at the reception} */
    public Dist payment()         { return payment; }
    /** {@return service time in the X-ray room} */
    public Dist xray()            { return xray; }
    /** {@return service time at the hygienist} */
    public Dist hygienist()       { return hygienist; }
    /** {@return service time at the dentist} */
    public Dist dentist()         { return dentist; }

    /**
     * Gives the default settings: a patient every 15 min, 40 % check-up, 25 % tooth pain,
     * 35 % cleaning, and typical service times.
     *
     * @return the default settings
     */
    public static SimulationParams defaults() {
        return new SimulationParams(15, 0.40, 0.25,
                new Dist(3, 1), new Dist(2, 0.5),
                new Dist(8, 4), new Dist(25, 25), new Dist(20, 36));
    }
}