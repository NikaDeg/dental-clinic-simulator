package view.frame;

/**
 * Every drawing around the frame, in wake order (the order they start moving).
 * <p>
 * Each picture file is a row of poses, drawn at double size.
 * <ul>
 *   <li>x, y: top left corner inside the frame</li>
 *   <li>width, height: size of one pose on screen</li>
 *   <li>poses: how many poses are in the row</li>
 *   <li>seconds: how long one full round takes</li>
 * </ul>
 */
public enum FrameSprite {

    /** The red devil with a hammer, top left. */
    DEVIL_HAMMER("a_red.png", 1, 2, 135, 237, 8, 1.0),
    /** The dentist at the top. */
    DENTIST_TOP("a_den1.png", 201, 2, 162, 108, 8, 0.95),
    /** The moth at the top. */
    MOTH_TOP("a_mot1.png", 154, 27, 47, 40, 3, 0.45),
    /** A star. */
    STAR_1("a_st1.png", 386, 11, 25, 25, 3, 1.27),
    /** A sparkle. */
    SPARKLE_2("a_sp2.png", 408, 60, 20, 20, 3, 1.44),
    /** The worm. */
    WORM("a_worm.png", 455, 1, 53, 101, 6, 2.4),
    /** A star. */
    STAR_2("a_st2.png", 538, 71, 21, 22, 3, 1.44),
    /** The knight. */
    KNIGHT("a_knight.png", 589, 15, 132, 90, 4, 1.2),
    /** A sparkle. */
    SPARKLE_1("a_sp1.png", 704, 12, 24, 24, 3, 1.27),
    /** The snail. */
    SNAIL("a_snail.png", 697, 21, 100, 71, 4, 2.0),
    /** The saw, top right. */
    SAW("a_saw.png", 844, 8, 117, 230, 4, 0.8),
    /** A sparkle. */
    SPARKLE_4("a_sp4.png", 870, 278, 20, 20, 3, 1.78),
    /** The forceps. */
    FORCEPS("a_forceps.png", 899, 263, 30, 69, 3, 1.7),
    /** The drill. */
    DRILL("a_drill.png", 864, 317, 95, 266, 4, 0.5),
    /** A star. */
    STAR_4("a_st4.png", 935, 539, 22, 21, 3, 1.78),
    /** The dental pick. */
    PICK("a_pick.png", 881, 530, 30, 63, 3, 1.4),
    /** The blob, bottom right. */
    BLOB("a_blob.png", 844, 600, 115, 201, 6, 1.5),
    /** A sparkle. */
    SPARKLE_5("a_sp5.png", 808, 702, 20, 20, 3, 1.95),
    /** The dentist at the bottom. */
    DENTIST_BOTTOM("a_den2.png", 683, 694, 102, 97, 8, 0.85),
    /** The moth at the bottom. */
    MOTH_BOTTOM("a_mot2.png", 646, 713, 37, 41, 3, 0.4),
    /** A star. */
    STAR_5("a_st5.png", 637, 688, 23, 23, 3, 1.95),
    /** The guide at the bottom. */
    GUIDE("a_guide.png", 154, 710, 125, 69, 3, 0.75),
    /** A star. */
    STAR_6("a_st6.png", 168, 693, 21, 22, 3, 2.12),
    /** The grinning moon, bottom left; it hops when a patient enters. */
    MOON("a_moon.png", 0, 634, 164, 167, 8, 5.6),
    /** The lily on the left. */
    LILY("a_lily.png", 0, 314, 109, 320, 6, 2.4),
    /** A sparkle. */
    SPARKLE_3("a_sp3.png", 8, 410, 20, 20, 3, 1.61),
    /** The dental mirror. */
    MIRROR("a_mirror.png", 0, 288, 34, 63, 3, 1.5),
    /** A star. */
    STAR_3("a_st3.png", 86, 243, 21, 22, 3, 1.61);

    /** Picture file in {@code /images/frame/}. */
    public final String file;
    /** Left edge inside the frame. */
    public final double x;
    /** Top edge inside the frame. */
    public final double y;
    /** Width of one pose on screen. */
    public final double width;
    /** Height of one pose on screen. */
    public final double height;
    /** How many poses are in the row. */
    public final int poses;
    /** How long one full round takes, in seconds. */
    public final double seconds;

    /**
     * Describes one drawing.
     *
     * @param file    picture file in {@code /images/frame/}
     * @param x       left edge inside the frame
     * @param y       top edge inside the frame
     * @param width   width of one pose on screen
     * @param height  height of one pose on screen
     * @param poses   how many poses are in the row
     * @param seconds how long one full round takes
     */
    FrameSprite(String file, double x, double y, double width, double height, int poses, double seconds) {
        this.file = file;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.poses = poses;
        this.seconds = seconds;
    }
}
