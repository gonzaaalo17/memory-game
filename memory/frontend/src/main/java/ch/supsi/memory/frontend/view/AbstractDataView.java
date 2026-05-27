package ch.supsi.memory.frontend.view;

import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.TranslationController;
import ch.supsi.memory.frontend.controller.TranslationEventController;

import java.util.EnumMap;
import java.util.Map;

public abstract class AbstractDataView implements DataView {
    protected final Map<GameEvent, Runnable> eventHandlers = new EnumMap<>(GameEvent.class);

    protected final TranslationEventController translationEventController = TranslationController.getInstance();

    @Override
    public void update(GameEvent event) {
        Runnable h = eventHandlers.get(event);
        if (h != null) h.run();
    }
}