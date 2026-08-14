package ch.supsi.memory.frontend.view;

import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.TranslationController;
import ch.supsi.memory.frontend.controller.TranslationEventController;

/*
 * Interface that all views must implement.
 * Defines the update() method called by the EventBus every time a game event occurs.
 */


public interface DataView {
    void update(GameEvent event);

}
