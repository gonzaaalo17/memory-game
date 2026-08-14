package ch.supsi.memory.frontend.view;


import javafx.scene.Node;

/**
 * JavaFX version of ControlledView.
 * Adds getNode() to retrieve the visual element to place in the scene,
 * and onStart() to set the initial state of the view when the app launches.
 */

public interface ControlledFxView extends ControlledView {
    Node getNode();
    // for all the actions that need to be setted only on the start of the Game
    void onStart();
}
