package view.theme;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import javafx.scene.image.Image;
import javafx.scene.text.Font;

/**
 * Loads the pictures and fonts from the resources, and small text helpers for the theme.
 */
public class Assets {

    /** Not used: the class has only static methods. */
    private Assets() {
    }

    /** Every picture is loaded once and then reused. */
    private static final Map<String, Image> IMAGES = new HashMap<>();

    /**
     * Puts a thin space between letters, because JavaFX CSS has no letter-spacing: "DENTIST" -&gt; "D E N T I S T".
     *
     * @param text the text
     * @return the text with a space between every letter
     */
    public static String spaced(String text) {
        return String.join(" ", text.split(""));
    }

    /**
     * Gives a picture from the resources; it is loaded only the first time.
     *
     * @param path resource path, for example {@code /images/frame/a_moon.png}
     * @return the picture
     * @throws IllegalArgumentException if there is no such file
     */
    public static Image image(String path) {
        return IMAGES.computeIfAbsent(path, Assets::loadImage);
    }

    /**
     * Loads a picture from the resources.
     *
     * @param path resource path
     * @return the picture
     * @throws IllegalArgumentException if there is no such file
     */
    private static Image loadImage(String path) {
        InputStream stream = Assets.class.getResourceAsStream(path);

        if (stream == null) {
            throw new IllegalArgumentException("Image not found: " + path);
        }

        return new Image(stream);
    }

    /** Loads the fonts of the theme (Old Standard and Courier Prime), so the CSS can use them. */
    public static void loadFonts() {
        loadFont("/fonts/OldStandard-Regular.ttf");
        loadFont("/fonts/OldStandard-Bold.ttf");
        loadFont("/fonts/CourierPrime-Regular.ttf");
        loadFont("/fonts/CourierPrime-Bold.ttf");

    }

    /**
     * Loads one font file from the resources and prints its family name.
     *
     * @param path resource path of a .ttf file
     * @throws IllegalArgumentException if there is no such file or it is not a font
     */
    public static void loadFont(String path) {
        InputStream stream = Assets.class.getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalArgumentException("Image not found: " + path);
        }

        Font font = Font.loadFont(stream, 18);
        if (font == null) {
            throw new IllegalArgumentException("Not a valid font: " + path);
        }

         System.out.println(font.getFamily());

    }
}