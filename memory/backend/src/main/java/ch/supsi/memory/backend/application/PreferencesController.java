package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.business.PreferencesModel;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;

import java.io.IOException;
import java.util.List;

public class PreferencesController {

    private static PreferencesController myself;
    private final PreferencesBusinessInterface preferencesModel;

    protected PreferencesController() {
        /**
         * Instances preferences at constructor and potentially other objects for saving and loading
         * saved games when they are implemented.
         */

        this.preferencesModel = PreferencesModel.getInstance();
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }
        return myself;
    }

    public PreferencesBusinessInterface loadPreferences() throws ClusterSizeException, InvalidLanguageException, IOException {
        this.preferencesModel.loadPreferences();
        return this.preferencesModel; //returns whole object for flexibility purposes
    }

    public void updateLanguage(String newLanguage) throws InvalidLanguageException, IOException{
        this.preferencesModel.updateLanguage(newLanguage);
    }

    public void updateClusterSize(int size) throws IOException, ClusterSizeException {
        this.preferencesModel.updateClusterSize(size);
    }

    public int[] getAllowedClusterSizes(){
        return this.preferencesModel.getAllowedClusterSizes();
    }

    public List<String> getAllowedLanguages(){
        return this.preferencesModel.getSupportedLanguages();
    }

    //GetLanguage
    public String getCurrentLanguage() {
        return preferencesModel.getLanguage();
    }

    //GetClusterSize
    public int getClusterSize() {
        return preferencesModel.getClusterSize();
    }

    // for testing
    // TODO remove
    public static void resetInstance() {
        myself = null;
    }
}

