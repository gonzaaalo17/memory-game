package ch.supsi.memory.frontend.controller;

public abstract class AbstractController {
    private static final EventBus eventBus = EventBus.getInstance();

    protected void publish(GameEvent event) {
        eventBus.publish(event);
    }
}
