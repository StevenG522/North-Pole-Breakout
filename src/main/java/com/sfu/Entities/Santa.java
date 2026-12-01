package com.sfu.Entities;

import com.sfu.Game;

import java.awt.*;
/**
 * The {@code Santa} class represents an enemy entity that moves towards the player
 * and has different states for idle and moving directions. The Santa entity spawns
 * at a random position and moves towards the player's position with a speed adjustment.
 */
public class Santa extends Enemy {
    /**
     * Constructs a Santa entity that moves towards the player.
     * 
     */

     private final String SantaUpIdle = "/Santa/Santa.png";
     private final String SantaUpMoving = "/Santa/Santa.png";
     private final String SantaRightIdle = "/Santa/Santa.png";
     private final String SantaRightMoving = "/Santa/Santa.png";
     private final String SantaDownIdle = "/Santa/Santa.png";
     private final String SantaDownMoving = "/Santa/Santa.png";
     private final String SantaLeftIdle = "/Santa/Santa.png";
     private final String SantaLeftMoving = "/Santa/Santa.png";

    /**
     * Constructs a Santa entity that spawns at a random position and moves towards the player.
     * The speed of the Santa entity is adjusted based on the provided {@code speedAdjustment}.
     *
     * @param game The game object that contains game-related data.
     * @param speedAdjustment The adjustment factor for the Santa's speed.
     */
    public Santa(Game game, double speedAdjustment) {
        super(game);
        this.game = game;
        super.collisionArea = new Rectangle(9 * 4, 2 * 4, 9 * 16, 20 * 6);
        if (!spawnAtRandomOpenSpace(columnAggroRange, rowAggroRange)){
            System.out.println("spawn failed");
        }
        super.speed += speedAdjustment;
        super.defaultSpeed = speed;
        super.scale = 1.5; // manually set scale if it should be different from default
        loadImages(SantaUpMoving, SantaUpIdle, SantaDownMoving,
                SantaDownIdle, SantaRightMoving, SantaRightIdle,
                SantaLeftMoving, SantaLeftIdle);
    }
    /**
     * Constructs a Santa entity with a specified position and speed adjustment.
     * The Santa will spawn at the given x and y coordinates and move towards the player.
     *
     * @param game The game object that contains game-related data.
     * @param x The x-coordinate for the Santa's spawn position.
     * @param y The y-coordinate for the Santa's spawn position.
     * @param speedAdjustment The adjustment factor for the Santa's speed.
     */
    public Santa(Game game, int x, int y, double speedAdjustment) {
        super(game);
        this.game = game;
        super.collisionArea = new Rectangle(9 * 2, 2 * 4, 9 * 10, 20 * 6);
        xPosition = x;
        yPosition = y;
        updateCollisionValues();
        occupyTiles();
        super.speed += speedAdjustment;
        super.defaultSpeed = speed;
        super.scale = 1.5; // manually set scale if it should be different from default
        loadImages(SantaUpMoving, SantaUpIdle, SantaDownMoving,
                SantaDownIdle, SantaRightMoving, SantaRightIdle,
                SantaLeftMoving, SantaLeftIdle);
    }
    /**
     * Updates the position of the Santa entity by moving it towards the player's position.
     * This method uses the player's current position to update Santa's movement.
     */
    @Override
    public void update(){
        Point playerPosition = game.getPlayerPosition();
        super.updatePosition(playerPosition.x, playerPosition.y);
    }
}
