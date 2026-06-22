# Space Invaders — Java

A classic Space Invaders arcade game implemented in Java with Swing and
AWT, featuring real-time gameplay, collision detection, level
progression, persistent high scores, and background music.

## Project Structure
SpaceInvaders.java   — Main game panel, game loop, rendering, input handling

GameObject.java      — Abstract base class for all game entities

Object2D.java        — Interface defining position/collision behavior

Ship.java            — Player-controlled ship

Alien.java           — Enemy alien with autonomous movement and firing

Laser.java           — Player projectile

Missile.java         — Alien projectile

Explosion.java       — Timed explosion animation

Shooter.java         — Generic interface for firing entities

GameData.java        — Shared game constants

SoundManager.java    — Background music playback

background.jpg       — Game background image

backgroundmusic.wav  — Background music track

highscore.txt        — Persistent high score storage

## How to Run
javac *.java

java SpaceInvaders

Make sure `background.jpg` and `backgroundmusic.wav` are in the same
folder as the compiled `.class` files.

## How to Play

1. Click **Start** to begin
2. Use **Left Arrow** / **Right Arrow** to move the ship
3. Press **Spacebar** to fire lasers
4. Destroy all aliens in a wave to advance to the next level and earn
   an extra life
5. Avoid alien missiles and direct alien contact — losing all 3 lives
   ends the game
6. Your high score is automatically saved and loaded between sessions

## Architecture Highlights

- `GameObject` (abstract) implements `Object2D`, giving every entity
  consistent position, bounding box, and collision detection
- `Shooter<T extends GameObject>` is a generic interface implemented by
  both `Ship` (fires `Laser`) and `Alien` (fires `Missile`)
- A 60 FPS Swing `Timer` drives movement, collision checks, alien firing
  cooldowns, and explosion animation updates every frame
