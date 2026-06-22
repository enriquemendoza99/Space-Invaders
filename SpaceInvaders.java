import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.Random;

public class SpaceInvaders extends JPanel implements KeyListener,ActionListener{
    //Constants for the game dimensions
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    private static final int SHIP_WIDTH = 50;
    private static final int SHIP_HEIGHT = 30;
    private static final int ALIEN_WIDTH = 40;
    public static final int ALIEN_HEIGHT = 30;
    private static final int LASER_WIDTH = 5;
    private static final int LASER_HEIGHT = 20;
    private static final int MISSILE_WIDTH = 5;
    private static final int MISSILE_HEIGHT = 20;
    private static final int SHIP_SPEED = 5;
    private static final int ALIEN_SPEED = 2;
    private static final int LASER_SPEED = 5;
    private static final int MISSILE_SPEED = 3;
    private static final int INITIAL_ALIEN_COUNT = 20;
    private static final int ALIENS_DESTROYED_TO_INCREASE_SPEED = 5;

    //Entities in the game
    private Ship ship;
    private ArrayList<Alien> aliens;
    private ArrayList<Laser> lasers;
    private ArrayList<Missile> missiles;
    private ArrayList<Explosion> explosions;

    //Timer for game loop
    private Timer timer;

    //Game state variables
    private int score;
    private int lives;
    private boolean gameRunning;
    private int aliensDestroyedInGroup;
    private int aliensInCurrentGroup;
    private int highScore;
    private int currentLevel = 1;
    private int livesAwardedPerLevel = 1;

    //Background image
    private BufferedImage backgroundImage;

    //Background music
    private SoundManager soundManager;

    //Start/Pause button
    private JButton startPauseButton;
    public SpaceInvaders() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        //Initialize entities and game state
        ship = new Ship(WIDTH / 2 - SHIP_WIDTH / 2,
                HEIGHT - SHIP_HEIGHT - 10);
        aliens = new ArrayList<>();
        lasers = new ArrayList<>();
        missiles = new ArrayList<>();
        explosions = new ArrayList<>();
        timer = new Timer(1000 / 60, this);
        score = 0;
        lives = 3;
        gameRunning = false;

        try {
            backgroundImage =
                    ImageIO.read(getClass().getResource("background.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Load and start background music. SoundManager and the wav file
        // existed in the project but were never wired up to the game.
        soundManager = new SoundManager("backgroundmusic.wav");
        soundManager.playLoop();

        initializeAliens();
        loadHighScore();

        // Initialize the start/pause button
        startPauseButton = new JButton("Start");
        startPauseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleGame(); // Toggle between start and pause states
            }
        });
        add(startPauseButton); // Add the button to the panel

        // Place the button at the bottom of the panel
        setLayout(new BorderLayout());
        add(startPauseButton, BorderLayout.SOUTH);
    }

    /**
     * Method to load the high score in the file
     */
    private void loadHighScore() {
        try {
            BufferedReader reader = new BufferedReader(new
                    FileReader("highscore.txt"));
            String line = reader.readLine();
            if (line != null) {
                highScore = Integer.parseInt(line);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method to save the high score of the game
     */
    private void saveHighScore() {
        try {
            BufferedWriter writer = new BufferedWriter(new
                    FileWriter("highscore.txt"));
            writer.write(Integer.toString(highScore));
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method to update the high score of the game
     */
    private void updateHighScore() {
        if (score > highScore) {
            highScore = score;
            saveHighScore();
        }
    }
    /**
     * Method to toggle between start and pause states
     */
    private void toggleGame() {
        if (!gameRunning) {
            startGame();
        } else {
            pauseGame();
        }
    }

    /**
     * Method to start the game
     */
    private void startGame() {
        gameRunning = true;
        startPauseButton.setText("Pause");
        timer.start();
        requestFocusInWindow();
    }

    /**
     * Method to pause the game
     */
    private void pauseGame() {
        gameRunning = false;
        startPauseButton.setText("Start");
        timer.stop();
    }

    /**
     * Method to initialize aliens at the start of the game
     */
    private void initializeAliens() {
        aliensInCurrentGroup = INITIAL_ALIEN_COUNT;
        aliensDestroyedInGroup = 0;
        int x = 50;
        int y = 50;
        Random random = new Random();
        for (int i = 0; i < INITIAL_ALIEN_COUNT; i++) {
            aliens.add(new Alien(x, y));
            x += 70;
            if (x > WIDTH - ALIEN_WIDTH - 50) {
                x = 50;
                y += 50;
            }
        }
    }

    /**
     * Method to paint the game components
     * @param g the <code>Graphics</code> object to protect
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(),
                    null);
        }

        drawShip(g);
        drawAliens(g);
        drawLasers(g);
        drawMissiles(g);
        drawExplosions(g);
        drawInfo(g);
    }

    /**
     * Method to draw the ship
     * @param g the graphics object to be used for painting
     */
    private void drawShip(Graphics g) {
        ship.draw(g);
    }

    /**
     * Method to draw the aliens
     * @param g the graphics object to be used for painting
     */
    private void drawAliens(Graphics g) {
        for (Alien alien : aliens) {
            alien.draw(g);
        }
    }

    /**
     * Method to draw the laser
     * @param g the graphics object to be used for painting
     */
    private void drawLasers(Graphics g) {
        for (Laser laser : lasers) {
            laser.draw(g);
        }
    }

    /**
     * Method to draw the missile
     * @param g the graphics object to be used for painting
     */
    private void drawMissiles(Graphics g) {
        for (Missile missile : missiles) {
            missile.draw(g);
        }
    }

    /**
     * Method to draw the explosion
     * @param g the graphics object to be used for painting
     */
    private void drawExplosions(Graphics g) {
        for (Explosion explosion : explosions) {
            explosion.draw(g);
        }
    }
    /**
     * Method to draw the score and lives
     * @param g the graphics object to be used for painting
     */
    private void drawInfo(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, 10, 40);
    }

    /**
     * ActionListener method for game updates
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkCollisions();
            repaint();
        }
    }

    /**
     * Method to check if the aliens were destroyed
     * @return True when the aliens were destroyed
     */
    private boolean allAliensDestroyed() {
        return aliens.isEmpty();
    }

    /**
     * Method to update the game state
     */
    private void updateGame() {
        moveShip();
        moveAliens();
        moveLasers();
        moveMissiles();
        updateAlienCooldowns();
        spawnAlienMissiles();
        updateExplosions();
        // Check if all aliens are destroyed
        if (allAliensDestroyed()) {
            respawnAliens();
            increaseAlienSpeed();
            advanceToNextLevel();
        }
    }

    /**
     * Method to update the explosion animations
     */
    private void updateExplosions() {
        Iterator<Explosion> iterator = explosions.iterator();
        while (iterator.hasNext()) {
            Explosion explosion = iterator.next();
            explosion.update();
            if (!explosion.isActive()) {
                iterator.remove(); // Remove the explosion if it's
                // no longer active
            }
        }
    }

    /**
     * Method to respawn the aliens
     */
    private void respawnAliens() {
        aliensInCurrentGroup = INITIAL_ALIEN_COUNT; // Reset the number of
        // aliens in the new group
        aliensDestroyedInGroup = 0;
        initializeAliens();
    }

    /**
     * Method to increase the alien speed
     */
    private void increaseAlienSpeed() {
        for (Alien alien : aliens) {
            alien.setSpeed(alien.getSpeed() + 1); // Increase alien speed
        }
    }

    /**
     * Method to move the ship
     */
    private void moveShip() {
        ship.move();
    }

    /**
     * Method to move the aliens
     */
    private void moveAliens() {
        boolean moveDown = false;
        for (Alien alien : aliens) {
            alien.move();
            if (alien.getX() <= 0 || alien.getX() >= WIDTH - ALIEN_WIDTH) {
                moveDown = true;
            }
        }
        if (moveDown) {
            for (Alien alien : aliens) {
                alien.reverseDirection();
                alien.moveDown();
            }
        }
    }

    /**
     * Method to move the lasers
     */
    private void moveLasers() {
        for (Laser laser : lasers) {
            laser.move();
        }
    }

    /**
     * Method to move the missiles
     */
    private void moveMissiles() {
        for (Missile missile : missiles) {
            missile.move();
        }
    }

    /**
     * Method to add a level when the aliens were destroyed
     */
    private void advanceToNextLevel() {
        currentLevel++;
        awardExtraLives();
    }

    /**
     * Method to add an extra live when the player destroy all the aliens
     */
    private void awardExtraLives() {
        lives += livesAwardedPerLevel;
    }
    /**
     * Method to update the alien cool down
     */
    private void updateAlienCooldowns() {
        for (Alien alien : aliens) {
            alien.updateCooldown();
        }
    }

    /**
     * Method to spawn alien missiles
     */
    private void spawnAlienMissiles() {
        for (Alien alien : aliens) {
            Missile missile = alien.fire();
            if (missile != null) {
                missiles.add(missile);
            }
        }
    }

    /**
     * Method to check for collisions
     */
    private void checkCollisions() {
        checkShipCollision();
        checkAlienCollision();
        checkLaserCollision();
        checkMissileCollision();
    }

    /**
     * Method to check for ship collisions
     */
    private void checkShipCollision() {
        Iterator<Missile> missileIterator = missiles.iterator();
        while (missileIterator.hasNext()) {
            Missile missile = missileIterator.next();
            if (missile.intersects(ship)) {
                missileIterator.remove();
                lives--;
                if (lives == 0) {
                    gameOver();
                } else {
                    ship.setX(WIDTH / 2 - SHIP_WIDTH / 2);
                }
                return;
            }
        }
    }

    /**
     * Method to check for alien collisions
     */
    private void checkAlienCollision() {
        Iterator<Alien> alienIterator = aliens.iterator();
        while (alienIterator.hasNext()) {
            Alien alien = alienIterator.next();
            if (alien.intersects(ship)) {
                gameOver();
            }
            // BUG FIX: the original code removed from 'lasers' while
            // iterating over it with a for-each loop, which throws
            // ConcurrentModificationException intermittently whenever
            // multiple lasers were on screen at once. Fixed by using an
            // explicit Iterator and calling iterator.remove() instead.
            Iterator<Laser> laserIterator = lasers.iterator();
            while (laserIterator.hasNext()) {
                Laser laser = laserIterator.next();
                if (laser.intersects(alien)) {
                    // Add explosion at the center of the destroyed alien
                    explosions.add(new Explosion(alien.getX() +
                            ALIEN_WIDTH / 2, alien.getY() + ALIEN_HEIGHT / 2,
                            ALIEN_WIDTH, 10)); // Duration of 20 frames
                    alienIterator.remove();
                    laserIterator.remove();
                    score += 10; // Increment score by 10 each time an alien
                    // is destroyed
                    return;
                }
            }
        }
    }

    /**
     * Method to check for lasers collisions
     */
    private void checkLaserCollision() {
        Iterator<Laser> laserIterator = lasers.iterator();
        while (laserIterator.hasNext()) {
            Laser laser = laserIterator.next();
            if (laser.getY() < 0) {
                laserIterator.remove();
                continue;
            }
            if (laser.intersects(ship)) {
                laserIterator.remove();
                lives--;
                if (lives == 0) {
                    gameOver();
                } else {
                    ship.setX(WIDTH / 2 - SHIP_WIDTH / 2);
                }
                return;
            }
        }
    }

    /**
     * Method to check for missile collisions
     */
    private void checkMissileCollision() {
        // BUG FIX: the original code removed from 'missiles' while
        // iterating over it with a for-each loop, which throws
        // ConcurrentModificationException intermittently whenever
        // multiple missiles were on screen at once. Fixed by using an
        // explicit Iterator and calling iterator.remove() instead.
        Iterator<Missile> missileIterator = missiles.iterator();
        while (missileIterator.hasNext()) {
            Missile missile = missileIterator.next();
            if (missile.getY() > HEIGHT) {
                missileIterator.remove();
            }
        }
    }

    /**
     * Method to check when the game is over
     */
    private void gameOver() {
        gameRunning = false;
        soundManager.stop();
        updateHighScore();
        // Display game over message with high score
        JOptionPane.showMessageDialog(this,
                "Game Over!\nScore: " + score + "\nHigh Score: " +
                        highScore,
                "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * KeyListener method for handling key presses
     * @param e the event to be processed
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT) {
            ship.keyPressed(e);
        } else if (keyCode == KeyEvent.VK_RIGHT) {
            ship.keyPressed(e);
        } else if (keyCode == KeyEvent.VK_SPACE) {
            lasers.add(ship.fire());
        }
    }

    /**
     * KeyListener method for handling key releases
     * @param e the event to be processed
     */
    @Override
    public void keyReleased(KeyEvent e) {
        ship.keyReleased(e);
    }

    /**
     * KeyListener method for handling key typing
     * @param e the event to be processed
     */
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Space Invaders");
        SpaceInvaders game = new SpaceInvaders();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.pauseGame();
    }
}