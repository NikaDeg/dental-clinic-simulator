package view.theme;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;

/**
 * Moves a ProgressBar to a new value with a short animation instead of jumping.
 * <pre>
 *   SmoothProgress.animateTo(bar, 0.75);   // glides from where it is now to 75 %
 *   SmoothProgress.set(bar, 0);            // jumps at once (for a reset)
 * </pre>
 * A new value while the bar is still moving stops the old animation and
 * continues from where the bar is, so fast updates stay smooth.
 * Call it on the JavaFX thread (the controller already uses Platform.runLater).
 */
public final class SmoothProgress {

    /** How long one move takes. Shorter = snappier, longer = softer. */
    private static final Duration DURATION = Duration.millis(300);

    /** Where the running animation of a bar is kept (in the bar's own properties map). */
    private static final String KEY = "smoothProgress.timeline";

    /** Not used: the class has only static methods. */
    private SmoothProgress() { }

    /**
     * Glides the bar from where it is now to the target value.
     *
     * @param bar    the progress bar
     * @param target the new value, 0.0 to 1.0 (other values are clamped)
     */
    public static void animateTo(ProgressBar bar, double target) {
        stop(bar);
        Timeline timeline = new Timeline(new KeyFrame(DURATION,
                new KeyValue(bar.progressProperty(), clamp(target), Interpolator.EASE_OUT)));
        bar.getProperties().put(KEY, timeline);
        timeline.play();
    }

    /**
     * Sets the bar at once, without animation (for a reset).
     *
     * @param bar   the progress bar
     * @param value the new value, 0.0 to 1.0 (other values are clamped)
     */
    public static void set(ProgressBar bar, double value) {
        stop(bar);
        bar.setProgress(clamp(value));
    }

    /**
     * Stops the animation of the bar, if one is running.
     *
     * @param bar the progress bar
     */
    private static void stop(ProgressBar bar) {
        Object running = bar.getProperties().remove(KEY);
        if (running instanceof Timeline) {
            ((Timeline) running).stop();
        }
    }

    /**
     * Keeps a value between 0.0 and 1.0.
     *
     * @param v the value
     * @return the value, at least 0.0 and at most 1.0
     */
    private static double clamp(double v) {
        return Math.min(1.0, Math.max(0.0, v));
    }
}
