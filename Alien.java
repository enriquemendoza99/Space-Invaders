import java.awt.Graphics;
import java.awt.Color;
import java.util.Random;

class Alien extends GameObject implements Shooter<Missile> {
    public static final int WIDTH = 40;
    public static final int HEIGHT = 30;
    private static final int SPEED = 1;
    private static final int FIRE_INTERVAL = 100;
    private int fireCooldown;
    private int speed;
    private boolean movingRight;
    /**
     * Constructor to create the Alien
     * @param x X-coordinate of the object
     * @param y Y-coordinate of the object
     */
    public Alien(int x, int y) {
        super(x, y, WIDTH, HEIGHT);
        fireCooldown = new Random().nextInt(FIRE_INTERVAL);
        movingRight=true;
    }

    /**
     * Method to draw the Alien
     * @param g the graphics object to be used for painting
     */
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, WIDTH, HEIGHT);
    }

    /**
     * Method to move the aliens
     */
    public void move() {
        if (movingRight) {
            x += SPEED;
        } else {
            x -= SPEED;
        }
    }

    /**
     * Method to reverse the direction of the aliens
     */
    public void reverseDirection() {
        movingRight = !movingRight;
    }

    /**
     * Method to move down the aliens
     */
    public void moveDown(){
        y += SpaceInvaders.ALIEN_HEIGHT;
    }

    /**
     * Method to set the speed of the aliens
     * @param speed the speed of ship
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /**
     * Method to get the speed of the ship
     * @return the speed of the ship
     */
    public int getSpeed(){
        return speed;
    }

    /**
     * Method to throw a fire from the alien
     * @return the missile in the position of the aliens
     */
    @Override
    public Missile fire() {
        if (fireCooldown <= 0) {
            fireCooldown = FIRE_INTERVAL;
            return new Missile(x + WIDTH / 2 - Missile.WIDTH / 2,
                    y + HEIGHT);
        }
        return null;
    }

    /**
     * Method to update the timer and decrement
     */
    public void updateCooldown() {
        fireCooldown--;
    }
    /**
     * Method to get a string of the coordinate of the object
     * @return a string with the coordinates of the object
     */
    @Override
    public String toString() {
        return "Alien at (" + x + ", " + y + ")";
    }
}

