package ch.supsi.memory.frontend.controller;

import ch.supsi.memory.frontend.view.DataView;

import java.util.ArrayList;
import java.util.List;

public class EventBus {
    private static EventBus myself;
    private final List<DataView> views = new ArrayList<>();

    public static EventBus getInstance() {
        if(myself == null)
            myself = new EventBus();

        return myself;
    }
    public void subscribe(DataView view) { views.add(view); }


    public void publish(GameEvent event) {
        views.forEach(o -> o.update(event));
    }
}
