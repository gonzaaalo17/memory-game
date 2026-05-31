package ch.supsi.memory.frontend.view.cli;

import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.PlayerEventController;
import ch.supsi.memory.frontend.controller.PreferencesController;
import ch.supsi.memory.frontend.controller.PreferencesEventController;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.UncontrolledCliView;

public class PreferencesViewCli extends AbstractDataView implements UncontrolledCliView {
    private static PreferencesViewCli myself;

    private PreferencesEventController preferencesEventController;

    private PreferencesViewCli() {
        preferencesEventController = PreferencesController.getInstance();
    }

    public static PreferencesViewCli getInstance(){
        if (myself == null)
            myself = new PreferencesViewCli();

        return myself;
    }

    @Override
    public void initialize(AbstractModel model) {
        eventHandlers.put(GameEvent.LANGUAGE_CHANGED, this::show);
        eventHandlers.put(GameEvent.CLUSTER_CHANGED, this::show);
    }

    @Override
    public void show(){
        System.out.println("==================== "+ translationEventController.getTranslation("label.preferences")+" ====================");
        System.out.println(translationEventController.getTranslation("lang.used")+": "+preferencesEventController.getLanguage());
        System.out.println(translationEventController.getTranslation("cluster.used")+": "+preferencesEventController.getCluster());
    }
}
