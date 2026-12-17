package view.frame;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import view.theme.Assets;

/**
 * One creature of the frame, played like a flipbook: a window slides over its row of poses.
 * The poses jump (no smooth transitions), so it looks hand-drawn.
 * <pre>
 *   play()       loops through the poses
 *   setRate(r)   faster or slower (1 = the speed from FrameSprite)
 *   settle()     slows down, finishes the round and stops on pose 0
 *   wake(delay)  waits, twitches for 0.5 s, then plays
 *   stop()       stops at once on pose 0
 * </pre>
 */
public class Flipbook {

    /** How long the twitch before play() lasts. */
    private static final double TWITCH_SECONDS = 0.5;
    /** How often the twitch flips the pose. */
    private static final double TWITCH_STEP = 0.1;

    /** The rate used while settling, so the last round looks like it is running out. */
    private static final double SETTLE_RATE = 0.5;

    /** Which creature, with its picture, place, size and speed. */
    private final FrameSprite sprite;
    /** Shows one pose of the picture. */
    private final ImageView view;
    /** Flips to the next pose, again and again. */
    private final Timeline loop;

    /** The twitch before playing, or {@code null}. */
    private Timeline wakeUp;
    /** The pose shown now. */
    private int pose;
    /** The speed, 1 = normal. */
    private double rate = 1.0;
    /** {@code true} while finishing the last round before stopping. */
    private boolean settling;

    /**
     * Creates the flipbook of a creature, showing pose 0.
     *
     * @param sprite the creature
     */
    public Flipbook(FrameSprite sprite) {
        this.sprite = sprite;

        view = new ImageView(Assets.image("/images/frame/" + sprite.file));
        view.setFitWidth(sprite.width);
        view.setFitHeight(sprite.height);
        view.setSmooth(true);
        view.relocate(sprite.x, sprite.y);
        show(0);

        loop = new Timeline(new KeyFrame(Duration.seconds(sprite.seconds / sprite.poses), e -> next()));
        loop.setCycleCount(Animation.INDEFINITE);
    }

    /** {@return the image view to put into the frame} */
    public ImageView getView() {
        return view;
    }

    /** {@return the creature of this flipbook} */
    public FrameSprite getSprite() {
        return sprite;
    }

    /** Loops through the poses at the current rate. */
    public void play() {
        settling = false;
        loop.setRate(rate);
        loop.play();
    }

    /**
     * 1 = normal speed. Kept for later if the flipbook is not playing now.
     *
     * @param rate the speed
     */
    public void setRate(double rate) {
        this.rate = rate;
        if (!settling) {
            loop.setRate(rate);
        }
    }

    /**
     * Waits delay seconds, twitches between pose 0 and 1 for half a second, then plays.
     *
     * @param delay seconds to wait first
     */
    public void wake(double delay) {
        stopWakeUp();
        wakeUp = new Timeline();
        int flips = (int) Math.round(TWITCH_SECONDS / TWITCH_STEP);
        for (int i = 0; i < flips; i++) {
            int p = (i % 2 == 0) ? 1 : 0;
            wakeUp.getKeyFrames().add(new KeyFrame(Duration.seconds(delay + i * TWITCH_STEP), e -> show(p)));
        }
        wakeUp.getKeyFrames().add(new KeyFrame(Duration.seconds(delay + TWITCH_SECONDS), e -> {
            show(0);
            play();
        }));
        wakeUp.play();
    }

    /** Slows down, finishes the round it is in, and stops on pose 0. */
    public void settle() {
        stopWakeUp();
        if (loop.getStatus() != Animation.Status.RUNNING || pose == 0) {
            stop();
            return;
        }
        settling = true;
        loop.setRate(Math.min(rate, SETTLE_RATE));
    }

    /** Stops at once and shows pose 0. */
    public void stop() {
        stopWakeUp();
        loop.stop();
        settling = false;
        show(0);
    }

    /** Shows the next pose; while settling, stops when back at pose 0. */
    private void next() {
        show((pose + 1) % sprite.poses);
        if (settling && pose == 0) {
            loop.stop();
            settling = false;
        }
    }

    /** Stops the twitch, if one is going on. */
    private void stopWakeUp() {
        if (wakeUp != null) {
            wakeUp.stop();
            wakeUp = null;
        }
    }

    /**
     * The picture file is a row of poses at double size: show only pose p.
     *
     * @param p the pose number, from 0
     */
    private void show(int p) {
        pose = p;
        double w = sprite.width * 2;
        double h = sprite.height * 2;
        view.setViewport(new Rectangle2D(p * w, 0, w, h));
    }
}
