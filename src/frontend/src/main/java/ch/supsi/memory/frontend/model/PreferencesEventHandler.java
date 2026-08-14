package ch.supsi.memory.frontend.model;

import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;

import java.util.List;

public interface PreferencesEventHandler extends EventHandler{
    boolean changeLanguage (String newLan);

    boolean changeCluster(int newClu);

    List<String> getAllowedLanguages();

    int[] getAllowedClusterSizes();
}
