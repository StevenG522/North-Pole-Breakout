package com.sfu.Menus;

/**
 * The GameResult class encapsulates the results of a game,
 * including difficulty level, score, and total playtime.
 */
public class GameResult{

    private String difficultyLevel; // Store difficulty level
    private int score; // Store score
    private double time; // Store time

    /**
     * Constructs a GameResult object with the specified difficulty level, score, and time.
     *
     * @param difficulty The difficulty level of the game (e.g., "Easy", "Medium", "Hard").
     * @param score The final score achieved by the player.
     * @param time The total time spent in the game, in seconds.
     */
    public GameResult(String difficulty, int score, double time){

        this.difficultyLevel = difficulty;
        this.score = score;
        this.time = time;

    }
    /**
     * Returns the difficulty level of the game.
     *
     * @return A string representing the difficulty level.
     */
    public String getDifficultyLevel(){
        return this.difficultyLevel;
    }
    /**
     * Returns the final score achieved by the player.
     *
     * @return An integer representing the player's score.
     */
    public int getScore(){
        return this.score;
    }
    /**
     * Returns the total time spent in the game.
     *
     * @return A double representing the playtime in seconds.
     */
    public double getTime(){
        return this.time;
    }



}