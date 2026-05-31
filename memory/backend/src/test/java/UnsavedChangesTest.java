import ch.supsi.memory.backend.application.GameController;

import java.nio.file.Path;
import java.nio.file.Paths;

public class UnsavedChangesTest {

    public static void main(String[] args) {

        try {

            System.out.println("=== UNSAVED CHANGES TEST ===");

            GameController controller = GameController.getInstance();

            controller.startApplication();

            System.out.println("[OK] Application started");

            // =========================
            // SAVE CLEAN GAME
            // =========================
            Path savePath = Paths.get(
                    System.getProperty("user.home"),
                    "unsaved-test-save.json"
            );

            controller.saveGame(savePath);

            System.out.println("[OK] Initial save completed");

            // =========================
            // MAKE UNSAVED CHANGES
            // =========================
            System.out.println("\n[MAKE UNSAVED CHANGES]");

            controller.flip(new int[]{0, 0});

            System.out.println("[OK] Board modified");

            // =========================
            // CLOSE CHECK
            // =========================
            System.out.println("\n[CLOSE CHECK]");

            if (!controller.hasSavedChanges()) {
                System.out.println("[OK] Unsaved changes detected");
            } else {
                throw new RuntimeException(
                        "ERROR: unsaved changes not detected"
                );
            }

            System.out.println("\n=== UNSAVED TEST PASSED ===");

        } catch (Exception e) {

            System.err.println("=== UNSAVED TEST FAILED ===");
            e.printStackTrace();
        }
    }
}
