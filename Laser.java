import java.awt.*;

public class Laser extends GameObject {
    public static final int WIDTH = 3;
    public static final int HEIGHT = 10;
    private static final int SPEED = 8;
    /**
     * Constructor to create the Laser
     * @param x X-coordinate of the object
     * @param y Y-coordinate of the object
     */
    public Laser(int x, int y) {
        super(x, y, WIDTH, HEIGHT);
    }
    public void move() {
        y -= SPEED;
    }

    /**
     * Method to draw the laser
     * @param g the graphics object to be used for painting
     */
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, WIDTH, HEIGHT);
    }
    /**
     * Method to get a string of the coordinate of the object
     * @return a string with the coordinates of the object
     */
    @Override
    public String toString() {
        return "Laser at (" + x + ", " + y + ")";
    }
}

