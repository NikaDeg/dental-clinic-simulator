package view.clinic;

import java.io.IOException;

import javafx.beans.DefaultProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import view.theme.Assets;

/**
 * One room of the clinic plan, as a template with two slots (layout in /fxml/Room.fxml).
 * <pre>{@code
 *   <Room title="Dentist">
 *       <side> ...top-right corner: the picture, or the seat while running... </side>
 *       ...anything else goes under the title: fields, stats...
 *   </Room>
 * }</pre>
 */
@DefaultProperty("content") // children written straight inside <Room> go to getContent()
public class Room extends StackPane {

    /** The title of the room. */
    @FXML private Label title;
    /** The slot under the title. */
    @FXML private VBox slot;
    /** The corner slot. */
    @FXML private StackPane side;

    /** The title as it was given, before it is spaced. */
    private String name = "";

    /**
     * Loads the room template from {@code /fxml/Room.fxml}.
     *
     * @throws IllegalStateException if the FXML file cannot be loaded
     */
    public Room() {
        FXMLLoader loader = new FXMLLoader(Room.class.getResource("/fxml/Room.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load Room.fxml", e);
        }
    }

    /**
     * title="Dentist" in FXML: shown in capitals with spaced letters, D E N T I S T.
     *
     * @return the title as it was given
     */
    public String getTitle() { return name; }

    /**
     * Sets the title; it is shown in capitals with spaced letters.
     *
     * @param name the title, for example "Dentist"
     */
    public void setTitle(String name) {
        this.name = name;
        title.setText(Assets.spaced(name.toUpperCase()));
    }

    /**
     * The slot under the title.
     *
     * @return the children of the slot
     */
    public ObservableList<Node> getContent() { return slot.getChildren(); }

    /**
     * The corner (top right unless sideAlignment says otherwise): {@code <side>...</side>} in FXML.
     *
     * @return the node in the corner, or {@code null} if it is empty
     */
    public Node getSide() { return side.getChildren().isEmpty() ? null : side.getChildren().get(0); }

    /**
     * Puts a node into the corner, replacing the old one.
     *
     * @param node the node for the corner
     */
    public void setSide(Node node) { side.getChildren().setAll(node); }

    /**
     * Which corner the side sits in: sideAlignment="TOP_LEFT" in FXML. TOP_RIGHT if not set.
     *
     * @return the corner, or {@code null} if not set
     */
    public Pos getSideAlignment() { return StackPane.getAlignment(side); }

    /**
     * Moves the side to another corner.
     *
     * @param position the corner, for example {@code TOP_LEFT}
     */
    public void setSideAlignment(Pos position) { StackPane.setAlignment(side, position); }
}
