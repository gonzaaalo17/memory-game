package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;

import java.io.IOException;
import java.util.List;

public interface PreferencesBusinessInterface {
    void loadPreferences() throws IOException, InvalidLanguageException, ClusterSizeException;

    String getLanguage();

    void updateLanguage(String newLan) throws IOException, InvalidLanguageException;

    int getClusterSize();

    void updateClusterSize(int size) throws IOException, ClusterSizeException;

    int[] getAllowedClusterSizes();

    List<String> getSupportedLanguages();

}
