import ch.supsi.memory.backend.application.GameController;
import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.business.Card;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameEndTest {

    public static void main(String[] args) {

        try {
            System.out.println("=== GAME END TEST ===");

            GameController controller = GameController.getInstance();

            controller.startApplication();
            System.out.println("[OK] Application started");

            controller.initGame();
            System.out.println("[OK] New game initialized");

            // CHECK: game is NOT finished at start
            if (controller.isGameFinished()) {
                throw new RuntimeException("ERROR: game should not be finished at start");
            }
            System.out.println("[OK] Game correctly NOT finished at start");

            // Build map: valore carta -> lista di coordinate
            // showValue() bypassa lo stato HIDDEN e mostra il valore reale
            Board board = controller.debugGetBoard();
            Map<Character, List<int[]>> groups = buildGroupsMap(board);

            System.out.println("[INFO] Found " + groups.size() + " groups of matching cards");

            // Flip solo il primo gruppo e verifica che la partita non sia finita
            Character firstKey = groups.keySet().iterator().next();
            List<int[]> firstGroup = groups.remove(firstKey);

            for (int[] coords : firstGroup) {
                controller.flip(coords);
            }

            // isGameFinished() risolve internamente il pendingTurn prima del check
            if (controller.isGameFinished()) {
                throw new RuntimeException("ERROR: game should not be finished after one group");
            }
            System.out.println("[OK] Game correctly NOT finished after partial play");

            // Flippa tutti i gruppi rimanenti
            for (Map.Entry<Character, List<int[]>> entry : groups.entrySet()) {
                for (int[] coords : entry.getValue()) {
                    controller.flip(coords);
                }
            }
            System.out.println("[INFO] All card groups flipped");

            // CHECK: partita finita
            // isGameFinished() risolve il pendingTurn dell'ultimo cluster prima di checkare
            if (!controller.isGameFinished()) {
                throw new RuntimeException("ERROR: game should be finished after all cards matched");
            }
            System.out.println("[OK] Game correctly FINISHED after all cards matched");

            System.out.println("\n=== GAME END TEST PASSED ===");

        } catch (Exception e) {
            System.err.println("=== GAME END TEST FAILED ===");
            e.printStackTrace();
        }
    }

    private static Map<Character, List<int[]>> buildGroupsMap(Board board) {
        Map<Character, List<int[]>> groups = new HashMap<>();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 6; j++) {
                Card card = board.getCardFromGrid(new int[]{i, j});
                char value = card.showValue();

                groups.computeIfAbsent(value, k -> new ArrayList<>())
                        .add(new int[]{i, j});
            }
        }

        return groups;
    }
}