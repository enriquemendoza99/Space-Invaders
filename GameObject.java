import java.awt.Rectangle;

/**
 * Abstract class to represent an object
 */
public abstract class GameObject implements Object2D {
    protected int x; // X-coordinate of the object
    protected int y; // Y-coordinate of the object
    protected int width;// Width of the object
    protected int height;// Height of the object
    /**
     * Constructor to define the characteristic of an object
     * @param x X-coordinate of the object
     * @param y Y-coordinate of the object
     * @param width width of the object
     * @param height height of the object
     */
    public GameObject(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    /**
     * Method to get the x coordinate of the object
     * @return X - coordinate of the object
     */
    @Override
    public int getX() {
        return x;
    }
    /**
     * Method to get the y coordinate of the object
     * @return Y - coordinate of the object
     */
    @Override
    public int getY() {
        return y;
    }
    /**
     * Method to get the width of the object
     * @return the width of the object
     */
    @Override
    public int getWidth() {
        return width;
    }
    /**
     * Method to get the height of the object
     * @return the height of the object
     */
    @Override
    public int getHeight() {
        return height;
    }

    /**
     * Method to get the bounding rectangle of the object
     * @return the bounding of the object
     */
    @Override
    public Rectangle getBoundingRectangle() {
        return new Rectangle(x, y, width, height);
    }
    /**
     * Check the status if the object intersects with another object
     * @param object The other object to check.
     * @return True if the object intersects with another object
     */
    @Override
    public boolean intersects(Object2D object) {
        return getBoundingRectangle().intersects(object.getBoundingRectangle());
    }
    /**
     * Check the status if the object is out of bounds
     * @return True if the object is out of bounds
     */
    @Override
    public boolean isOutOfBounds() {
        return x < 0 || y < 0 || x + width > GameData.GAME_BOARD_WIDTH ||
                y + height > GameData.GAME_BOARD_HEIGHT;
    }
}
