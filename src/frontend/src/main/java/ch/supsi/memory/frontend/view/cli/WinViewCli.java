package ch.supsi.memory.frontend.view.cli;

import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.UncontrolledCliView;

public class WinViewCli extends AbstractDataView implements UncontrolledCliView {

    private static WinViewCli myself;

    private WinViewCli() {
    }

    public static WinViewCli getInstance(){
        if (myself == null)
            myself = new WinViewCli();

        return myself;
    }

    @Override
    public void initialize(AbstractModel model) {
        eventHandlers.put(GameEvent.GAME_FINISHED, this::show);
    }

    @Override
    public void show() {
        System.out.println(translationEventController.getTranslation("label.win"));
    }
}
