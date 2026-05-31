package ch.supsi.memory.frontend.controller;

/*
 * this abstract class permits to all the controllers (who control and manage all
 * the events of the match) to communicate which game event they've just executed
 * to the event bus (there's only one for all the controllers)
 */

public abstract class AbstractController {
    private static final EventBus eventBus = EventBus.getInstance();

    protected void publish(GameEvent event) {
        eventBus.publish(event);
    }
}
