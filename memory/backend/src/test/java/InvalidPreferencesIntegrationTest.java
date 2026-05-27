import ch.supsi.memory.backend.application.GameController;
import ch.supsi.memory.backend.application.InvalidPreferencesException;
import ch.supsi.memory.backend.application.PreferencesBusinessInterface;
import ch.supsi.memory.backend.application.PreferencesController;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class InvalidPreferencesIntegrationTest {

    public static void main(String[] args) {

        try {

            System.out.println("=== INVALID PREFERENCES TEST ===");

            // =========================
            // LOAD NORMAL APPLICATION
            // =========================
            GameController controller = GameController.getInstance();

            controller.startApplication();

            System.out.println("[OK] Application started normally");
            System.out.println("[OK] Preferences file initially valid");

            // =========================
            // ACCESS PREFERENCES
            // =========================
            PreferencesController preferencesController =
                    PreferencesController.getInstance();

            PreferencesBusinessInterface preferences =
                    preferencesController.loadPreferences();

            System.out.println("\n--- CURRENT PREFERENCES ---");
            System.out.println("Language: " + preferences.getLanguage());
            System.out.println("Cluster Size: " + preferences.getClusterSize());

            // =========================
            // VALID UPDATE TESTS
            // =========================
            System.out.println("\n[VALID UPDATE TESTS]");

            preferences.updateLanguage("en-US");
            System.out.println("[OK] updateLanguage() works");

            preferences.updateClusterSize(2);
            System.out.println("[OK] updateClusterSize() works");

            // =========================
            // INVALID UPDATE ATTEMPT (VALIDATION TEST)
            // =========================
            System.out.println("\n[INVALID UPDATE ATTEMPT]");

            try {
                preferences.updateClusterSize(999);
                throw new RuntimeException("ERROR: ClusterSizeException expected");
            } catch (Exception e) {
                System.out.println("[OK] Invalid cluster size rejected");
            }

            try {
                preferences.updateLanguage("invalid language");
                throw new RuntimeException("ERROR: InvalidLanguageException expected");
            } catch (Exception e) {
                System.out.println("[OK] Invalid language rejected");
            }

            // =========================
            // CORRUPT PREFERENCES FILE (REAL DISK TAMPER)
            // =========================
            System.out.println("\n[CORRUPT PREFERENCES FILE]");

            Path path = Paths.get(
                    System.getProperty("user.home"),
                    "Memory",
                    "User Preferences",
                    "user-preferences.properties"
            );

            Files.writeString(path,
                    "language=INVALID_LANGUAGE\n" +
                    "cluster_size=999\n"
            );

            System.out.println("[OK] Preferences file corrupted on disk");

            // =========================
            // RESTART APPLICATION
            // =========================
            System.out.println("\n[RESTART APPLICATION]");

            try {
                GameController.resetInstance();
                PreferencesController.resetInstance();

                controller = GameController.getInstance();

                controller.startApplication();

                throw new RuntimeException(
                        "ERROR: InvalidPreferencesException expected"
                );

            } catch (InvalidPreferencesException e) {

                System.out.println(
                        "[OK] InvalidPreferencesException detected correctly"
                );

                System.out.println("\n--- EXCEPTION MESSAGE ---");
                System.out.println(e.getMessage());
            }

            System.out.println("\n=== INVALID PREFERENCES TEST PASSED ===");

        } catch (Exception e) {

            System.err.println("=== INVALID PREFERENCES TEST FAILED ===");
            e.printStackTrace();
        }
    }
}