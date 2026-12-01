package com.sfu;

import com.sfu.Entities.Player;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/**
 * The KeyInput class handles the input from the player for directional movement in the game.
 * It maps the key presses (W, A, S, D) to actions and determines the movement direction.
 */
public class KeyInput {

    private final ArrayList<String> keyInputs = new ArrayList<>();
    Set<String> validInputs = new HashSet<>(Arrays.asList("WD", "WA", "SD", "SA", "DW", "AW", "DS", "AS"));
    Set<String> correctOrder = new HashSet<>(Arrays.asList("WD", "WA", "SD", "SA"));
    /**
     * Action for handling the "W" key press.
     */
    //functions for what to do on key press
    public class wAction extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            if (!keyInputs.contains("W")){
                keyInputs.add("W");
            }
        }
    }

    /**
     * Action for handling the "A" key press.
     */
    public class aAction extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            if (!keyInputs.contains("A")){
                keyInputs.add("A");
            }
        }
    }
    /**
     * Action for handling the "S" key press.
     */
    public class sAction extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            if (!keyInputs.contains("S")){
                keyInputs.add("S");
            }
        }
    }
    /**
     * Action for handling the "D" key press.
     */
    public class dAction extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            if (!keyInputs.contains("D")){
                keyInputs.add("D");
            }
        }
    }
    /**
     * Action for handling the "W" key release.
     */
    public class W_Release_Action extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            keyInputs.remove("W");
        }
    }
    /**
     * Action for handling the "A" key release.
     */
    public class A_Release_Action extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            keyInputs.remove("A");
        }
    }

    /**
     * Action for handling the "S" key release.
     */
    public class S_Release_Action extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            keyInputs.remove("S");
        }
    }
    /**
     * Action for handling the "D" key release.
     */
    public class D_Release_Action extends AbstractAction {
        public void actionPerformed(ActionEvent e) {
            keyInputs.remove("D");
        }
    }
    /**
     * Initializes the KeyInput object and sets up key bindings for the game.
     *
     * @param game The game object where key input handling is set up.
     */
    public KeyInput(Game game) {
        setupKeys(game);
    }
    /**
     * Maps keys to actions in the game for key press and key release events.
     *
     * @param game The game object to which the key bindings are added.
     */
    public void setupKeys(Game game){

        Action wPressed = new KeyInput.wAction();
        Action aPressed = new KeyInput.aAction();
        Action sPressed = new KeyInput.sAction();
        Action dPressed = new KeyInput.dAction();
        Action wReleased = new KeyInput.W_Release_Action();
        Action aReleased = new KeyInput.A_Release_Action();
        Action sReleased = new KeyInput.S_Release_Action();
        Action dReleased = new KeyInput.D_Release_Action();

        // maps keystroke to an Action variable which then calls its function
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("W"), "w pressed");
        game.getActionMap().put("w pressed", wPressed);
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("A"), "a pressed");
        game.getActionMap().put("a pressed", aPressed);
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("S"), "s pressed");
        game.getActionMap().put("s pressed", sPressed);
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("D"), "d pressed");
        game.getActionMap().put("d pressed", dPressed);

        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(87,0,
                true), "released W");
        game.getActionMap().put("released W", wReleased);
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(65,0,
                true), "released A");
        game.getActionMap().put("released A", aReleased);
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(83,0,
                true), "released S");
        game.getActionMap().put("released S", sReleased);
        game.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(68,0,
                true), "released D");
        game.getActionMap().put("released D", dReleased);

        game.setFocusable(true);
    }

    /**
     * Finds the latest valid keyboard inputs and converts it into a string
     *
     * @return A string that is either empty, or related to a directional input
     */
    public String determineMovingDirection(){

        if (keyInputs.isEmpty()){
            return "";
        }

        if (keyInputs.size() == 1){
            return keyInputs.get(0);
        }

        String lastInput = keyInputs.get(keyInputs.size()-1);
        String secondLastInput = keyInputs.get(keyInputs.size()-2);

        String diagonalMove = lastInput + secondLastInput;

        if (this.validInputs.contains(diagonalMove)) {
            if(this.correctOrder.contains(diagonalMove)){
                return diagonalMove;
            }
            return secondLastInput + lastInput;
        }
        else {
            return lastInput;
        }
    }

    /**
     * Checks if there are any key inputs.
     *
     * @return True if no keys are pressed, false otherwise.
     */
    public boolean isEmpty(){
        return keyInputs.isEmpty();
    }

    // Getter methods for action objects

    public Action getWAction() {
        return new wAction();
    }

    public Action getAAction() {
        return new aAction();
    }

    public Action getSAction() {
        return new sAction();
    }

    public Action getDAction() {
        return new dAction();
    }
}
