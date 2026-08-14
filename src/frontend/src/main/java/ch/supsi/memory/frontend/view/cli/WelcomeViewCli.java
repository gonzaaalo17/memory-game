package ch.supsi.memory.frontend.view.cli;

import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.TranslationController;
import ch.supsi.memory.frontend.controller.TranslationEventController;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.DataView;
import ch.supsi.memory.frontend.view.UncontrolledCliView;

public class WelcomeViewCli extends AbstractDataView implements UncontrolledCliView {

    private static WelcomeViewCli myself;

    private WelcomeViewCli(){}

    public static WelcomeViewCli getInstance(){
        if (myself == null)
            myself = new WelcomeViewCli();

        return myself;
    }

    @Override
    public void initialize(AbstractModel model) {
        eventHandlers.put(GameEvent.START, this::show);
    }

    @Override
    public void show() {
        System.out.println("==============================");
        System.out.println(translationEventController.getTranslation("label.welcome"));
        System.out.println("==============================");
    }
}
