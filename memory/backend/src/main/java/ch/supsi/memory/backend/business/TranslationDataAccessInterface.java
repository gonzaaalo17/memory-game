package ch.supsi.memory.backend.business;

import java.util.List;

public interface TranslationDataAccessInterface {
    List<String> getSupportedLanguages();

    String getTranslationOf(String key, String lang);
}
