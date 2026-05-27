import ch.supsi.memory.backend.application.PreferencesController;
import ch.supsi.memory.backend.application.PreferencesBusinessInterface;
import ch.supsi.memory.backend.application.TranslationController;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;

public class ManualTranslationsTest {

    public static void main(String[] args) {

        try {
            System.out.println("=== START TRANSLATIONS TEST ===");

            // =========================
            // LOAD PREFERENCES
            // =========================
            PreferencesController preferencesController =
                    PreferencesController.getInstance();

            TranslationController translationController =
                    TranslationController.getInstance();

            PreferencesBusinessInterface preferences =
                    preferencesController.loadPreferences();

            System.out.println("[OK] Preferences loaded");
            System.out.println("Current language: "
                    + preferences.getLanguage());

            // =========================
            // TEST SUPPORTED LANGUAGES
            // =========================
            System.out.println("\n=== SUPPORTED LANGUAGES ===");

            for (String lang : preferences.getSupportedLanguages()) {
                System.out.println("- " + lang);
            }

            // =========================
            // TEST CURRENT LANGUAGE
            // =========================
            System.out.println("\n=== CURRENT LANGUAGE TRANSLATIONS ===");

            testTranslations(translationController);

            // =========================
            // SWITCH TO ITALIAN
            // =========================
            System.out.println("\n=== SWITCH TO IT IT ===");

            preferences.updateLanguage("it-CH");

            preferences = preferencesController.loadPreferences();

            System.out.println("[OK] Language changed to: "
                    + preferences.getLanguage());

            testTranslations(translationController);

            // =========================
            // SWITCH TO ENGLISH
            // =========================
            System.out.println("\n=== SWITCH TO EN US ===");

            preferences.updateLanguage("en-US");

            preferences = preferencesController.loadPreferences();

            System.out.println("[OK] Language changed to: "
                    + preferences.getLanguage());

            testTranslations(translationController);

            // =========================
            // INVALID LANGUAGE TEST
            // =========================
            System.out.println("\n=== INVALID LANGUAGE TEST ===");

            try {

                preferences.updateLanguage("fake language");

                throw new RuntimeException(
                        "ERROR: InvalidLanguageException expected"
                );

            } catch (InvalidLanguageException e) {

                System.out.println(
                        "[OK] InvalidLanguageException triggered correctly"
                );
            }

            System.out.println("\n=== TRANSLATIONS TEST PASSED ===");

        } catch (Exception e) {

            System.err.println("\n=== TRANSLATIONS TEST FAILED ===");
            e.printStackTrace();
        }
    }

    // =========================
    // TEST SOME TRANSLATIONS
    // =========================
    private static void testTranslations(
            TranslationController controller
    ) {

        try {

            String[] keys = {
                    "label.sourceCode",
                    "label.versioning",
                    "label.settings",
                    "label.language"
            };

            for (String key : keys) {

                String translation =
                        controller.getTranslationOf(key);

                System.out.println(
                        key + " -> " + translation
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Translation test failed"
            );

            e.printStackTrace();
        }
    }
}