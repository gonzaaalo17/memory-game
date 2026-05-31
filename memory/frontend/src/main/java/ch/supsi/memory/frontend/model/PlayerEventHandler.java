package ch.supsi.memory.frontend.model;

public interface PlayerEventHandler extends EventHandler {

    boolean flip(int[] coords);

    char getCardValue(int row, int col);

    // add all the relevant missing behaviours
    // ...

}
