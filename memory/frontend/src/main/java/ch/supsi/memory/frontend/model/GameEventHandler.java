package ch.supsi.memory.frontend.model;

import java.nio.file.Path;

public interface GameEventHandler extends EventHandler {

    void startApplication();

    //void startApplicationWithLoadedGame(Path path);

    boolean newGame();

    boolean save();

    boolean load();

    boolean quit();
    // add all the relevant missing behaviours
    // ...

}
