package ch.supsi.memory.backend.business;

import java.io.IOException;

public interface PreferencesDataAccessInterface {
    boolean preferencesExist();

    void createDefaultTree() throws IOException;

    String readUserPreferencesLanguage() throws IOException;

    void updateUserPreferencesLanguage(String newLan) throws IOException;

    int readUserPreferencesClusterSize() throws IOException;

    void updateUserPreferencesClusterSize(int newSize) throws IOException;
}
