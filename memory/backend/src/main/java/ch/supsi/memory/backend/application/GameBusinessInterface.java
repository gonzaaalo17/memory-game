package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

public interface GameBusinessInterface {

    void initGame() throws ClusterSizeException;

    boolean flip(int[] coords);

    Board saveBoardState();

    void loadBoard(Board savedBoard);
    
    boolean hasUnsavedChanges();

    void markSaved();

    char getCardValue(int[] coords);

}
