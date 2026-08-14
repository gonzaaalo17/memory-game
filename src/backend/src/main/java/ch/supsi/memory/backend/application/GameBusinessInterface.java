package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

public interface GameBusinessInterface {

    //make a new Board
    void initGame(int clusterSize) throws ClusterSizeException;

    boolean flip(int[] coords);

    Board saveBoardState();

    void loadBoardAndCluster(Board savedBoard, int clusterSize);
    
    boolean hasUnsavedChanges();

    void markSaved();

    char getCardValue(int[] coords);

    boolean isGameFinished();

    int getClusterSize();
}
