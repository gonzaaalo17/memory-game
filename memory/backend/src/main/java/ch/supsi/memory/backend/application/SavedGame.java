package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.business.Card;

public class SavedGame {
    /**
     * SavedGame is a way to store both current board and 
     * current preferences, so that a new board can be loaded with its respective 
     * user preferences. In accordance with requirement:
     * What happens when I load a saved game that has a cluster size that is different from the one that is being used?
     * I must allow the game to be loaded and played with the old cluster size.
     * This also entails, that the cluster size is a piece of information that must be saved together with the game.
     */

    private final Board board;
    private final int clusterSize;

    public SavedGame(Board board, int clusterSize) {
        this.board = board;
        this.clusterSize = clusterSize;
    }

    public Board getBoard() { return board; }
    public int getClusterSize() { return clusterSize; }

    public void normalizeBoard() {
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 6; j++){
                Card card = board.getCardFromGrid(new int[]{i, j});
                if (card.getFlipped()){
                    card.setHidden();
                }
            }
        }
    }
}