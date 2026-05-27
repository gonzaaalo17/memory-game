package ch.supsi.memory.backend.dataaccess;

import ch.supsi.memory.backend.business.PreferencesDataAccessInterface;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class PreferencesPropertiesDataAccess implements PreferencesDataAccessInterface {
    private final Path config_path;
    String currentUserHome;

    //Singleton on the PreferencesPropertiesDataAccess's Object to have only one instance
    static PreferencesPropertiesDataAccess myself;

    //Constructor
    private PreferencesPropertiesDataAccess() {
        currentUserHome = System.getProperty("user.home");
        this.config_path = Paths.get(currentUserHome,"Memory", "User Preferences", "user-preferences.properties");
    }

    //Singleton
    public static PreferencesPropertiesDataAccess getInstance(){
        if (myself == null) {
            myself = new PreferencesPropertiesDataAccess();
        }

        return myself;
    }

    //Methods
    @Override
    public boolean preferencesExist() {
        return Files.exists(this.config_path);
    }

    @Override
    public void createDefaultTree() throws IOException {
        /**
         * This function creates the whole tree if not existing.
         * Gets parent dirs of path and creates them first.
         * Then creates file in parent dirs.
         * Writes default values:
         *  language=EN
         *  cluster_size=2
         */

        Files.createDirectories(this.config_path.getParent());
        Files.createFile(this.config_path);

        // Create also a dir for saved games
        Path saved_games = Paths.get(this.currentUserHome, "Memory", "Saved Games");
        Files.createDirectories(saved_games);

        // Write default values in user-preferences file.
        try (FileWriter writer = new FileWriter(this.config_path.toFile())) {
            String defaultLanguage = "en-US";
            int defaultCluster = 2;

            //Store values on properties file
            Properties props = new Properties();
            props.setProperty("language", defaultLanguage);
            props.setProperty("cluster_size", String.valueOf(defaultCluster));
            props.store(writer, "User Preferences File");
        }
    }

    //Language Settings
    @Override
    public String readUserPreferencesLanguage() throws IOException {
        /**
         * This method reads on path where user preferences is located and sets variables.
         * The variables will remain as class instance variables for an easier access to them from MovieCSVReader
         */

        try (FileReader reader = new FileReader(this.config_path.toFile())) {
            Properties props = new Properties();
            props.load(reader);
            String lang = props.getProperty("language");

            if (lang == null) {
                throw new IOException("Missing language property.");
            }

            return lang.trim();
        }
    }

    @Override
    public void updateUserPreferencesLanguage(String newLan) throws IOException {
        if (!preferencesExist())
            throw new IOException("Preferences file does not exist.");

        Properties properties = new Properties();

        try (FileReader reader = new FileReader(this.config_path.toFile())) {
            properties.load(reader);
        }

        properties.setProperty("language", newLan);

        try (FileWriter writer = new FileWriter(this.config_path.toFile())) {
            properties.store(writer, "User Preferences File");
        }
    }

    @Override
    public int readUserPreferencesClusterSize() throws IOException{
        /**
         * This method reads on path where user preferences is located and sets variables.
         * The variables will remain as class instance variables for an easier access to them from MovieCSVReader
         */

        try (FileReader reader = new FileReader(this.config_path.toFile())) {
            Properties props = new Properties();
            props.load(reader);
            String cluster = props.getProperty("cluster_size");
            
            if (cluster == null) {
                throw new IOException("Missing language property.");
            }

            return Integer.parseInt(cluster.trim());
        
        }
    }

    @Override
    public void updateUserPreferencesClusterSize(int newSize) throws IOException {
        if (!preferencesExist()) {
            throw new IOException("Preferences file does not exist.");
        }

        Properties properties = new Properties();

        try (FileReader reader = new FileReader(this.config_path.toFile())) {
            properties.load(reader);
        }

        properties.setProperty("cluster_size", String.valueOf(newSize));

        try (FileWriter writer = new FileWriter(this.config_path.toFile())) {
            properties.store(writer, "User Preferences File");
        }
    }
}
