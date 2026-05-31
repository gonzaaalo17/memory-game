package ch.supsi.memory.frontend.controller;

import ch.supsi.memory.frontend.model.TranslationModel;

/*
 * this class manage all events regarding the translations deciding what to do
 * in case the failed or not,and they communicate it to the eventBus
 */

public class TranslationController implements TranslationEventController {
    private static TranslationController myself;

    private final TranslationModel translationModel;

    protected TranslationController() {
        translationModel = TranslationModel.getInstance();
    }

    public static TranslationController getInstance(){
        if (myself == null)
            myself = new TranslationController();

        return myself;
    }

    @Override
    public String getTranslation(String key) {
        return translationModel.getTranslationOf(key);
    }
}
