/**
 * The controller of the MVC structure: connects the user interface and the simulation engine.
 * <p>
 * {@link controller.IControllerVtoM} is what the UI uses, {@link controller.IControllerMtoV}
 * is what the engine uses, and {@link controller.Controller} implements both. Calls from the
 * engine thread are passed to the JavaFX thread.
 */
package controller;
