import ch.supsi.memory.backend.application.GameController;
import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.business.Card;

import java.nio.file.Path;
import java.nio.file.Paths;

public class ManualGameIntegrationTest {

    public static void main(String[] args) {

        try {
            System.out.println("=== START GAME INTEGRATION TEST (VISUAL) ===");

            GameController controller = GameController.getInstance();

            controller.startApplication();
            System.out.println("[OK] Application started");

            // =========================
            // INITIAL BOARD
            // =========================
            System.out.println("\n--- INITIAL BOARD (DEBUG REVEAL) ---");
            printBoardDebug(controller.debugGetBoard());

            System.out.println("\n--- INITIAL BOARD (VISIBLE) ---");
            printBoard(controller);

            // =========================
            // PLAY PHASE 1
            // =========================
            System.out.println("\n[PLAY PHASE 1]");

            controller.flip(new int[]{0, 0});
            printBoard(controller);

            controller.flip(new int[]{0, 1});
            printBoard(controller);

            controller.flip(new int[]{0, 2});
            printBoard(controller);

            // =========================
            // SAVE GAME (USER HOME PATH)
            // =========================
            System.out.println("\n[SAVE GAME - USER HOME PATH]");

            Path userHomeSave = Paths.get(
                    System.getProperty("user.home"),
                    "memory-test-save.json"
            );

            controller.saveGame(userHomeSave);

            System.out.println("[OK] Saved at: " + userHomeSave);

            System.out.println("\n--- BOARD AFTER SAVE ---");
            printBoard(controller);

            // =========================
            // MORE PLAY
            // =========================
            System.out.println("\n[PLAY PHASE 2]");

            controller.flip(new int[]{1, 0});
            printBoard(controller);

            controller.flip(new int[]{1, 1});
            printBoard(controller);

            controller.flip(new int[]{1, 2});
            printBoard(controller);

            // =========================
            // LOAD SAVED GAME
            // =========================
            System.out.println("\n[LOAD GAME]");

            controller.startApplicationWithLoadedGame(userHomeSave);

            System.out.println("\n--- BOARD AFTER LOAD (VISIBLE) ---");
            printBoard(controller);

            // =========================
            // PLAY AFTER LOAD
            // =========================
            System.out.println("\n[PLAY AFTER LOAD]");

            controller.flip(new int[]{2, 0});
            printBoard(controller);

            controller.flip(new int[]{2, 1});
            printBoard(controller);

            controller.flip(new int[]{2, 2});
            printBoard(controller);

            // =========================
            // FORCED MATCH TEST
            // =========================
            System.out.println("\n[FORCED MATCH TEST]");

            int[][] match = findMatch(controller.debugGetBoard());

            if (match != null) {

                System.out.println(
                        "Found match at: (" +
                                match[0][0] + "," + match[0][1] + ") and (" +
                                match[1][0] + "," + match[1][1] + ")"
                );

                controller.flip(match[0]);
                printBoard(controller);

                controller.flip(match[1]);
                printBoard(controller);

            } else {
                System.out.println("[ERROR] No match found");
            }

            // =========================
            // SAVE AGAIN (DEFAULT PATH)
            // =========================
            System.out.println("\n[SAVE AGAIN - DEFAULT PATH]");

            controller.saveGame(null);

            System.out.println("[OK] Saved using default path");

            System.out.println("\n--- FINAL BOARD ---");
            printBoard(controller);

            // =========================
            // FINAL CLOSE CHECK
            // =========================
            System.out.println("\n[FINAL CLOSE CHECK]");

            if (controller.canCloseApplication()) {
                System.out.println("[OK] Application can close safely");
            } else {
                throw new RuntimeException(
                        "ERROR: application should close safely"
                );
            }

            // =========================
            // INVALID MOVE TEST
            // =========================
            System.out.println("\n[INVALID MOVE TEST]");

            try {

                controller.flip(new int[]{999, 999});

                System.out.println(
                        "[WARNING] Invalid move did not throw exception"
                );

            } catch (Exception e) {

                System.out.println(
                        "[OK] Invalid move exception handled"
                );
            }

            System.out.println("\n=== TEST PASSED ===");

        } catch (Exception e) {

            System.err.println("=== TEST FAILED ===");
            e.printStackTrace();
        }
    }

    // =========================
    // PRINT VISIBLE BOARD
    // =========================
    private static void printBoard(GameController controller) {

        try {

            Board board = controller.debugGetBoard();

            System.out.println("\n--- VISIBLE BOARD ---");

            for (int i = 0; i < 6; i++) {

                for (int j = 0; j < 8; j++) {

                    Card c = board.getCardFromGrid(new int[]{i, j});

                    System.out.print(c.getValue() + " ");
                }

                System.out.println();
            }

            System.out.println("---------------------");

        } catch (Exception e) {

            System.out.println("Could not print board");
        }
    }

    // =========================
    // DEBUG BOARD FULL REVEAL
    // =========================
    private static void printBoardDebug(Board board) {

        System.out.println("\n--- DEBUG BOARD ---");

        for (int i = 0; i < 6; i++) {

            for (int j = 0; j < 8; j++) {

                Card c = board.getCardFromGrid(new int[]{i, j});

                System.out.print(c.showValue() + " ");
            }

            System.out.println();
        }

        System.out.println("-------------------");
    }

    // =========================
    // FIND AUTOMATIC MATCH
    // =========================
    private static int[][] findMatch(Board board) {

        for (int i = 0; i < 6; i++) {

            for (int j = 0; j < 8; j++) {

                Card c1 = board.getCardFromGrid(new int[]{i, j});

                for (int x = 0; x < 6; x++) {

                    for (int y = 0; y < 8; y++) {

                        if (i == x && j == y) {
                            continue;
                        }

                        Card c2 = board.getCardFromGrid(new int[]{x, y});

                        if (c1.showValue() == c2.showValue()) {

                            return new int[][]{
                                    {i, j},
                                    {x, y}
                            };
                        }
                    }
                }
            }
        }

        return null;
    }
}