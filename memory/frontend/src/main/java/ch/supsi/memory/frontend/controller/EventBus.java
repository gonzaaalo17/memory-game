package ch.supsi.memory.frontend.controller;

import ch.supsi.memory.frontend.view.DataView;

import java.util.ArrayList;
import java.util.List;

/*
 * this class take all those views who have reactions to different game events
 * so it collect them in a DataView list,when the controllers communicate to this
 * bus what game event has just happened this class communicate it to all the
 * DataViews so they can react to it at the same time
 */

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
