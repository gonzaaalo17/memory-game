package ch.supsi.memory.frontend.model;

import ch.supsi.memory.backend.application.TranslationController;

public class TranslationModel extends AbstractModel implements TranslationEventHandler{

    private static TranslationModel myself;

    private TranslationController backend;

    protected TranslationModel() {
        super();
        this.backend = TranslationController.getInstance();
    }

    public static TranslationModel getInstance(){
        if (myself == null)
            myself = new TranslationModel();

        return myself;
    }

    @Override
    public String getTranslationOf(String key) {
        return backend.getTranslationOf(key);
    }
}
