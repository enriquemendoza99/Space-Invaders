import java.awt.Color;
import java.awt.Graphics;

public class Explosion {
    private int x;
    private int y;
    private int size;
    private int duration; // Duration of the explosion in frames
    private int countdown; // Countdown timer to track how many frames the
    // explosion has been active

    public Explosion(int x, int y, int size, int duration) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.duration = duration;
        this.countdown = duration;
    }

    /**
     * Method to check if the timer is more than zero
     * @return the timer of the countdown
     */
    public boolean isActive() {
        return countdown > 0;
    }

    /**
     * Method to update the timer to disappear the explosion
     */
    public void update() {
        countdown--; // Decrement the countdown timer
    }

    /**
     * Method to draw the Explosion
     * @param g the graphics object to be used for painting
     */
    public void draw(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillOval(x - size / 2, y - size / 2, size, size);
    }
}
