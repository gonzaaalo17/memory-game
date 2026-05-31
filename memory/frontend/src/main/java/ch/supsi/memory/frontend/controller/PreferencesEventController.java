package ch.supsi.memory.frontend.controller;

import java.util.List;

public interface PreferencesEventController {

    void changeLanguage(String newLan);

    void changeCluster(int newClu);

    String getLanguage();

    int getCluster();

    List<String> getLanguageAvaiable();

    int[] getClusterSizeAvaiable();
}
