package com.sfu.Menus;

import javax.imageio.ImageIO;
import javax.swing.*;

import com.sfu.Game;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

/**
 * The {@code EndMenu} class represents a dialog displayed at the end of the game,
 * providing options for the player to either replay the game or exit to the main menu.
 * It displays the player's score, time, and a win/loss message.
 */
public class EndMenu extends JDialog implements ActionListener {
    
    private JButton playButton;
    private JButton quitButton;
    private BufferedImage background;
    
    private String resultMessage; // Win/Loss message

    private GameResult result;


    /**
     * Constructs the EndMenu dialog with options to replay or quit.
     *
     * @param parent The parent JFrame of this dialog.
     * @param difficulty The difficulty level selected by the player.
     * @param score The final score of the player.
     * @param time The total time the player spent in the game.
     * @param playerWon Boolean flag indicating if the player won or lost.
     */
    public EndMenu(JFrame parent, String difficulty, int score, double time, boolean playerWon) {
        super(parent, "Game Over", true);
        this.result = new GameResult(difficulty, score, time);
        // Set the win/loss message based on playerWon flag
        winOrLose(playerWon);

        // Set the layout to BoxLayout for vertical stacking
        setPreferredSize(getPreferredSize());

        readBackground();
        setUpLayout();
        initializeComponents();
        // Revalidate and repaint to ensure layout updates
        pack();
        setLocationRelativeTo(parent);
    }

    /**
     * Creates a styled button with specified attributes.
     *
     * @param text The text to display on the button.
     * @param size The size of the button.
     * @param font The font of the button text.
     * @return A configured {@code JButton} instance.
     */
    private JButton createButton(String text, Dimension size, Font font){
        JButton button = new JButton(text);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(this);
        return button;
    }

          /**
     * Set up the panel layout
     */
    private void setUpLayout(){
        BackgroundPanel back = new BackgroundPanel();
        back.setLayout(new BoxLayout(back, BoxLayout.Y_AXIS));
        setContentPane(back);
        
    }
    /**
     * Initializes and arranges all components in the end menu.
     */
    private void initializeComponents(){

        JLabel gameOver = createLabel("Game Over", 60, Component.CENTER_ALIGNMENT, Color.BLACK);
        JLabel resultLabel = createLabel(resultMessage, 50, Component.CENTER_ALIGNMENT, Color.WHITE);
        JLabel scoreLabel = createLabel("Score: " + result.getScore(), 30, Component.CENTER_ALIGNMENT, Color.WHITE);
        

        // Convert time to minutes and seconds
        int minutes = (int) result.getTime() / 60;
        int seconds = (int) result.getTime() % 60;
        String timeFormatted = String.format("%02d:%02d", minutes, seconds); // Format time

        JLabel timeLabel = createLabel("Time: " + timeFormatted, 30, Component.CENTER_ALIGNMENT, Color.BLACK);


      // Initialize buttons
        Dimension buttonSize = new Dimension(250, 70);
        playButton = createButton("Play Again", buttonSize, new Font("Serif", Font.PLAIN, 24));
        quitButton = createButton("Exit to Main Menu", buttonSize, new Font("Serif", Font.PLAIN, 24));
        

        addComponentsToPanel(gameOver, resultLabel, scoreLabel, timeLabel, playButton, quitButton);
    }
    /**
     * Adds the given components to the dialog's panel with spacing.
     *
     * @param components The components to add to the panel.
     */
    private void addComponentsToPanel(JComponent... components){

        JPanel panel = (JPanel) getContentPane();
        for (JComponent comp : components) {
        panel.add(comp);
        panel.add(Box.createVerticalStrut(20)); // Adjust spacing as needed
    }

    }
    /**
     * Creates a styled label with specified attributes.
     *
     * @param text The text to display on the label.
     * @param fontSize The font size of the text.
     * @param alignment The alignment of the text.
     * @param color The color of the text.
     * @return A configured {@code JLabel} instance.
     */
    private JLabel createLabel(String text, int fontSize, float alignment, Color color){

        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, fontSize));
        label.setAlignmentX(alignment);
        label.setForeground(color);
        return label;
        
    }

    /**
     * Returns the preferred size of the EndMenu dialog.
     *
     * @return Dimension object representing the preferred size.
     */
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(1024, 600); // Desired menu size here
    }


    /**
     * Determines the win or loss message based on the player's outcome.
     *
     * @param outcome {@code true} if the player won; {@code false} otherwise.
     */
    private void winOrLose(boolean outcome){
        if (outcome) {
            resultMessage = "You Win!";
        } else {
            resultMessage = "You Lost!";
        }
    }
    /**
     * Loads the background image for the end menu.
     */
    private void readBackground(){
        try {
            background = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Background/endBackground.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles button actions for replaying or exiting to the main menu.
     *
     * @param e The ActionEvent triggered by button press.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == playButton) {
            // Start the game with the selected difficulty
            JFrame mainFrame = (JFrame) getParent();
            Game newGame = Game.createGame(result.getDifficultyLevel(), mainFrame.getSize()); // Pass the difficulty level here
            mainFrame.setContentPane(newGame);
            mainFrame.revalidate(); // Refresh the main frame
            newGame.startGameThread(); // Start the game thread
            dispose();
        } else if (e.getSource() == quitButton) {
            // Exit to main menu
            JFrame mainframe = (JFrame) getParent();
            Menu menu = Menu.createMenu();
            mainframe.setContentPane(menu);
            mainframe.revalidate();
            dispose();
        }
    }

    /**
     * BackgroundPanel class is responsible for displaying the background image of the EndMenu.
     */
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (background != null) {
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    /**
     * Retrieves the replay button.
     *
     * @return The replay {@code JButton}.
     */
    public JButton getPlayButton() {
        return playButton;
    }
    /**
     * Retrieves the quit button.
     *
     * @return The quit {@code JButton}.
     */
    public JButton getQuitButton() {
        return quitButton;
    }
    /**
     * Retrieves the win/loss result message.
     *
     * @return The result message as a {@code String}.
     */
    public String getResultMessage() {
        return resultMessage;
    }

}
