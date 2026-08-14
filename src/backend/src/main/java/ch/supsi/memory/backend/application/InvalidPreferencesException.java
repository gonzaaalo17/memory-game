package ch.supsi.memory.backend.application;

import java.util.List;

import ch.supsi.memory.backend.business.PreferencesModel;

public class InvalidPreferencesException extends RuntimeException {
    public InvalidPreferencesException(Throwable cause) {
        super(buildMesage(), cause);
    }

    private static String buildMesage() {
        PreferencesBusinessInterface safePrefs = PreferencesModel.getInstance();
        int[] cluster_sizes = safePrefs.getAllowedClusterSizes();
        List<String> languages = safePrefs.getSupportedLanguages();

        return "The user preferences file is invalid or corrupted.\n" +
            "The file must contain the following:\n" +
            "language = " + languages + "\n" +
            "cluster_size = " + java.util.Arrays.toString(cluster_sizes) + "\n" +
            "Please, fix the file or remove it to reset defaults.";

    }
}
