package ch.supsi.memory.backend.application;
import ch.supsi.memory.backend.business.TranslationModel;

public class TranslationController {

    private static TranslationController myself;
    private final TranslationBusinessInterface translationBusiness;

    private TranslationController() {
        // Instances model on its own instance so that only this has to be instanced
        this.translationBusiness = TranslationModel.getInstance();
    }

    public static TranslationController getInstance() {
        if (myself == null)
            myself = new TranslationController();
        return myself;
    }

    public String getTranslationOf(String key) {
        return translationBusiness.getTranslationOf(key);
    }
}
