import java.awt.*;
public class Missile extends GameObject {
    public static final int WIDTH = 5;
    public static final int HEIGHT = 20;
    private static final int SPEED = 5;
    /**
     * Constructor to create the Missile
     * @param x X-coordinate of the object
     * @param y Y-coordinate of the object
     */
    public Missile(int x, int y) {
        super(x, y, WIDTH, HEIGHT);
    }

    /**
     * Method to move the missile
     */
    public void move(){
        y += SPEED;
    }

    /**
     * Method to draw the missile
     * @param g the graphics object to be used for painting
     */
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(getX(), getY(), WIDTH, HEIGHT);
    }
    /**
     * Method to get a string of the coordinate of the object
     * @return a string with the coordinates of the object
     */
    @Override
    public String toString() {
        return "Missile at (" + x + ", " + y + ")";
    }
}

