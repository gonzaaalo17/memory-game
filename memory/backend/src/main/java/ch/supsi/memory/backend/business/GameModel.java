package ch.supsi.memory.backend.business;

import ch.supsi.memory.backend.application.GameBusinessInterface;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

import java.util.ArrayList;
import java.util.List;

public class GameModel implements GameBusinessInterface {
    /**
     * GameModel implements the logic for flipping a card and applies changes on the board.
     * Implements also the logic for starting a new game.
     * Implements logic for loading a saved board.
     * Implements logic for saving current status of a board.
     * Saving / Loading  workflow will be done through GameController to FileManager and vice versa.
     * So it is enough to return the board when asked and load it into savedBoard when getting a new board.
     * If there is a savedBoard, it will be using upon game start.
     */

    private static GameModel myself;
    private Board board;
    private List<Card> selectedCards;

    private int clusterSize;
    private boolean hasUnsavedChanges; // for quitting app cleanly
    private boolean pendingTurnResolution; // for resolving issue with flip

    protected GameModel() {
//        this.board = new Board(8, 6, clusterSize);
//        //this.savedBoard = null;
        this.selectedCards = new ArrayList<>();
//        this.clusterSize = clusterSize;
        this.hasUnsavedChanges = false;
        this.pendingTurnResolution = false;
    }

    public static GameModel getInstance() {
        /**
         * NOTE: Although this class is implemented as a Singleton to remain consistent with the
         * initial project scaffolding, this design is not strictly ideal from a software engineering
         * perspective, since GameModel represents a game session state rather than a global resource.
         * However, it still works correctly under the project constraints, as user preferences
         * (e.g., cluster size) are cold-loaded at application startup and do not change during runtime.
         */

        if (myself == null) {
            myself = new GameModel();
        }
        return myself;
    }

    /*public static void resetInstance() {
        /**
         * ADDED NEW: 
         * This method is to reset the singleton instance to reload new user preferences 
         * when a game is loaded. If not, it would keep previous preferences.
         *

        myself = null;
    }*/

    //New Game only (we dont use the previous Grid)
    @Override
    public void initGame(int clusterSize) throws ClusterSizeException {
        this.clusterSize = clusterSize;
        this.board = new Board(8, 6, clusterSize);
        this.board.build();

        this.hasUnsavedChanges = false; // Here resets unsaved changes as it is a new board
        this.pendingTurnResolution = false;
    }

    // NEW METHOD: Checks if all cards are MATCHED to see if game is finished
    private boolean checkIfGameFinished() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 6; j++) {
                Card card = board.getCardFromGrid(new int[]{i, j});

                if (card.getState() != Card.State.MATCHED) {
                    return false;
                }
            }
        }

        return true;
    }

    private void resolveTurn() {
        char value = this.selectedCards.getFirst().getValue();
        boolean allSame = selectedCards.stream()
                .allMatch(card -> card.getValue() == value);

        if (allSame) {
            for (Card card : selectedCards) {
                card.setState(Card.State.MATCHED);
            }
        } else {
            for (Card card : selectedCards) {
                card.setState(Card.State.HIDDEN);
            }
        }

        this.selectedCards = new ArrayList<>();
    }

    @Override
    public boolean flip(int[] coords) {
        /**
         * Returns true or false depending on the card being able to flip or not. If the card is
         * already flipped or matched, doesn't make sense to flip it, so it returns false.
         * Returns true/false as given function on scaffolding returned true.
         * Depending on the cluster size, there is a selected cards list, so the user has to flip times = cluster size
         * if cluster is 3, user has to flip 3 cards. After that, turn is resolved, so if all the cards match, the status of those cards is set to MATCHED.
         * If not, cards return to be HIDDEN.
         * The cards in grid are updated as selectedCards stores only references to the cards inside grid and not copies.
         * 
         * UPDATE:
         * How does it resolve turn now?
         * It has a boolean for a pending resolution. 
         * In the last card of turn instead of resolving turn says -> There is a pending turn to be resolved
         * So in next round will check if there is a pending turn and since there will be, will resolve previous turn
         * So if cluster = 2:
         *    - TURN 1:
         *          - User flips card 1 - shown
         *          - User flips card 2 - shown - here bool is activated
         *    - TURN 2:
         *          - User flips card 1 - before showing card:
         *               - resolve turn - puts to HIDDEN / MATCHED
         *               - flips card 1
        */

        // If there is a pending resolution, before flipping next card, resolves turn
        if (this.pendingTurnResolution) {
            this.resolveTurn();
            this.pendingTurnResolution = false;
        }

        Card card = board.getCardFromGrid(coords);

        if (card == null)
            return false;

        if (card.getState() == Card.State.MATCHED){return false;}
        if (card.getState() == Card.State.FLIPPED){return false;}

        card.flip();
        this.selectedCards.add(card);

        this.hasUnsavedChanges = true; // Updates board so has unsaved changes

        if (this.selectedCards.size() == this.clusterSize) {
            this.pendingTurnResolution = true;
        }

        return true;
    }

    // Returns current status. To be used by Controller and then FileManager
    @Override
    public Board saveBoardState() {
        this.markSaved(); // resets state to false as changes have been saved
        return this.board;
    }

    //TODO da vedere se serve
    //Puts saved board on savedBoard so that it is used when a game is started
    @Override
    public void loadBoardAndCluster(Board savedBoard, int clusterSize) {
        this.board = savedBoard;
        this.clusterSize = clusterSize;

        // Resets everything to prepare for new game
        this.pendingTurnResolution = false;
        this.selectedCards = new ArrayList<>();
        this.hasUnsavedChanges = false; // Resets unsaved changes too as it is a new board
    }

    @Override
    public boolean hasUnsavedChanges() {
        /**
         * Saved changes logic:
         * Basically we want to know if there are any changes made on board state before
         * closing app. The only changes that can be made is through the flip() method.
         * So after every flip method, we change the flag to true, so we register that there 
         * are changes to save. This info is accessecd by controller using this method.
         * Workflow:
         * Frontend (can i close app?) -> Controller -> has unsavedchanges? (y/n) -> this method
         * this method says y/n -> controller (if y cant close app / if no can close app) -> frontend -> close app.
         */
        return hasUnsavedChanges;
    }

    @Override
    public void markSaved() {
        /**
         * After saved game we mark as false because there are no more changes to save.
         */
        this.hasUnsavedChanges = false;
    }

    @Override
    // Getter so that Controller returns status of the game to Frontend
    public boolean isGameFinished() {
        if (this.pendingTurnResolution) {
            this.resolveTurn();
            this.pendingTurnResolution = false;
        }

        return this.checkIfGameFinished();
    }

    @Override
    public char getCardValue(int[] coords) {
        return board.getCardFromGrid(coords).getValue();
    }

    // i have added this method because this is the cluster size of the game not of the preferences
    // (can be different if you load a game that is saved)
    @Override
    public int getClusterSize(){
        return this.clusterSize;
    }
}
