/**
 * A general three-phase discrete event simulation framework.
 * <p>
 * {@link simu.framework.Engine} runs the A, B and C phases in its own thread,
 * {@link simu.framework.EventList} keeps the future {@link simu.framework.Event}s in time order,
 * {@link simu.framework.Clock} holds the simulation time, and
 * {@link simu.framework.ArrivalProcess} creates new arrivals. The framework knows nothing
 * about dental clinics; the model is in {@link simu.model}.
 */
package simu.framework;
