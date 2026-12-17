package view.frame;

import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Scale;

/**
 * Holds one node (the illustrated frame) and shrinks it so it fits in the space it gets,
 * so the whole clinic is seen without scrolling. It never makes it bigger than its own size.
 * <p>
 * In FXML: {@code <FitPane VBox.vgrow="ALWAYS"><IllustratedFrame .../></FitPane>}
 */
public class FitPane extends Pane {

    /** Creates an empty pane (also used by FXML). */
    public FitPane() {
    }

    /** The scale put on the child. */
    private final Scale scale = new Scale(1, 1, 0, 0); // shrink from the top left corner

    /** Gives the child its own size, shrinks it to fit, and centres it left to right at the top. */
    @Override
    protected void layoutChildren() {
        if (getChildren().isEmpty()) {
            return;
        }
        Node child = getChildren().get(0);
        double w = child.prefWidth(-1);
        double h = child.prefHeight(-1);
        child.resize(w, h);

        // space left inside the padding
        double spaceW = getWidth() - snappedLeftInset() - snappedRightInset();
        double spaceH = getHeight() - snappedTopInset() - snappedBottomInset();

        double s = Math.min(1, Math.min(spaceW / w, spaceH / h));
        if (s <= 0) {
            return;
        }
        scale.setX(s);
        scale.setY(s);
        if (!child.getTransforms().contains(scale)) {
            child.getTransforms().add(scale);
        }

        // centred left to right, at the top
        double x = snappedLeftInset() + (spaceW - w * s) / 2;
        child.relocate(x, snappedTopInset());
    }

    // it may get smaller than the frame: that is the whole point
    /**
     * The pane may get as narrow as needed: the child is shrunk.
     *
     * @param height not used
     * @return 0
     */
    @Override
    protected double computeMinWidth(double height) {
        return 0;
    }

    /**
     * The pane may get as low as needed: the child is shrunk.
     *
     * @param width not used
     * @return 0
     */
    @Override
    protected double computeMinHeight(double width) {
        return 0;
    }
}
