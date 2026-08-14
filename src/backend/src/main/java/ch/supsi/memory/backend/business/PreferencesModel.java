package ch.supsi.memory.backend.business;

import ch.supsi.memory.backend.application.PreferencesBusinessInterface;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;
import ch.supsi.memory.backend.dataaccess.TranslationPropertiesDataAccess;
import ch.supsi.memory.backend.dataaccess.PreferencesPropertiesDataAccess;

import java.io.IOException;
import java.util.List;

public class PreferencesModel implements PreferencesBusinessInterface {
    private static PreferencesModel myself;
    private final PreferencesDataAccessInterface preferencesDataAccess;

    //We use it only to retrive the language that are supported
    private final TranslationDataAccessInterface translationPropertiesDataAccess;
    private final int[] allowed_clusters = {2, 3, 4, 6, 8}; // to be accessible from controller

    private String languageUsed;
    private int clusterSize;

    protected PreferencesModel() {
        /**
         * Instances preferences at constructor and potentially other objects for saving and loading
         * saved games when they are implemented.
         */

        this.translationPropertiesDataAccess = TranslationPropertiesDataAccess.getInstance();
        this.preferencesDataAccess = PreferencesPropertiesDataAccess.getInstance();
    }

    public static PreferencesModel getInstance() {
        if (myself == null) {
            myself = new PreferencesModel();
        }
        return myself;
    }

    public int[] getAllowedClusterSizes() {
        return this.allowed_clusters;
    }

    public List<String> getSupportedLanguages(){
        return translationPropertiesDataAccess.getSupportedLanguages();
    }

    //This validate is used by the loading from the file
    private String validateLanguage(String lang) throws InvalidLanguageException {
        if (!translationPropertiesDataAccess.getSupportedLanguages().contains(lang)) {
            throw new InvalidLanguageException(lang); //If is throwed app will be blocked (doesn't start)
        }
        return lang;
    }

    private int validateCluster(int clusterSize) throws ClusterSizeException {
        /**
         * Checks if the given cluster size is in valid cluster list.
         * If not, throws ClusterSizeException, and it is propagated all the way to GameController.
         * Handled at GameController StartApplication method.
         */

        for (int val : this.allowed_clusters) {
            if (val == clusterSize) {
                return clusterSize;
            }
        }
        throw new ClusterSizeException(clusterSize); //If is throwed app will be blocked (doesn't start)
    }

    public void loadPreferences() throws IOException, InvalidLanguageException, ClusterSizeException {
        /**
         * How does the application find the user's preferences file on its first run?
         * The application checks the existence of the user's preferences file.
         * If a preferences file is found, then it is used.
         * If it is not found, then a default file is created with default values.
         */

        if (!this.preferencesDataAccess.preferencesExist()) {
            this.preferencesDataAccess.createDefaultTree();
        }

        this.languageUsed = validateLanguage(this.preferencesDataAccess.readUserPreferencesLanguage());
        this.clusterSize = validateCluster(this.preferencesDataAccess.readUserPreferencesClusterSize());
    }

    //Language settings
    @Override
    public String getLanguage() {
        return this.languageUsed;
    }

    @Override
    public void updateLanguage(String newLan) throws IOException, InvalidLanguageException {
        this.validateLanguage(newLan); // Needs a validation here
        preferencesDataAccess.updateUserPreferencesLanguage(newLan);
    }

    //Cluster settings
    @Override
    public int getClusterSize() {
        return clusterSize;
    }

    @Override
    public void updateClusterSize(int size) throws IOException, ClusterSizeException {
        validateCluster(size); // Needs validation here too
        preferencesDataAccess.updateUserPreferencesClusterSize(size);
    }
}
