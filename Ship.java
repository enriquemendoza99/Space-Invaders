import java.awt.*;
import java.awt.event.KeyEvent;
public class Ship extends GameObject implements Shooter<Laser> {
    private static final int WIDTH =50;
    private static final int HEIGHT =20;
    private static final int SPEED =5;
    private boolean movingLeft;
    private boolean movingRight;
    /**
     * Constructor to create the ship
     * @param x X-coordinate of the object
     * @param y Y-coordinate of the object
     */
    public Ship(int x, int y) {
        super(x, y,WIDTH,HEIGHT);
    }

    /**
     * Method to draw the ship
     * @param g the graphics object to be used for painting
     */
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, WIDTH, HEIGHT);
    }

    /**
     * Method to move the ship
     */
    public void move() {
        if (movingLeft && x > 0) {
            x -= SPEED;
        }
        if (movingRight && x < SpaceInvaders.WIDTH - width) {
            x += SPEED;
        }
    }

    /**
     * Method to set the X - coordinate of the ship
     * @param newX X - coordinate of the ship
     */
    public void setX(int newX) {
        this.x = newX;
    }

    /**
     * KeyListener method for handling key presses
     * @param e the event to be processed
     */
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            movingLeft = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            movingRight = true;
        }
    }

    /**
     * KeyListener method for handling key releases
     * @param e the event to be processed
     */
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            movingLeft = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            movingRight = false;
        }
    }

    /**\
     * Method to fire a laser from the ship
     * @return the laser from the ship
     */
    @Override
    public Laser fire() {
        return new Laser(x + WIDTH / 2 - Laser.WIDTH / 2,
                y - Laser.HEIGHT);
    }
    /**
     * Method to get a string of the coordinate of the object
     * @return a string with the coordinates of the object
     */
    @Override
    public String toString() {
        return "Ship at (" + x + ", " + y + ")";
    }
}
