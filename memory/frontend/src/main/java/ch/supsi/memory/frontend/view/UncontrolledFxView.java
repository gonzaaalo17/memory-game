package ch.supsi.memory.frontend.view;

import javafx.scene.Node;

/**
 * JavaFX version of UncontrolledView.
 * Adds getNode() so the view can be placed in the scene layout.
 */


public interface UncontrolledFxView extends UncontrolledView {

    Node getNode();

}
