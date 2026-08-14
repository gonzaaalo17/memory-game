package ch.supsi.memory.backend.business;

import ch.supsi.memory.backend.application.PreferencesBusinessInterface;
import ch.supsi.memory.backend.application.TranslationBusinessInterface;
import ch.supsi.memory.backend.dataaccess.TranslationPropertiesDataAccess;

public class TranslationModel implements TranslationBusinessInterface {
    // We just need to get the language, we dont need to use dataaccess for that, but getLanguage from preferences model
    // This is because translations are implemented once language is validated from user prefs after StartApplication
    // So we just need to take the language

    private static TranslationModel myself;
    private final PreferencesBusinessInterface preferencesModel = PreferencesModel.getInstance();
    TranslationDataAccessInterface translationDataAccess = TranslationPropertiesDataAccess.getInstance();

    public static TranslationModel getInstance() {
        if (myself == null) {
            myself = new TranslationModel();
        }
        return myself;
    }

    // Get Translation
    // Here we just ask the preferences model to give us the current language (could be used through controller maybe)
    @Override
    public String getTranslationOf(String key) {
        String lang = preferencesModel.getLanguage();
        return this.translationDataAccess.getTranslationOf(key, lang);
    }
}
