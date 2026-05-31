package ch.supsi.memory.frontend.controller;

import java.nio.file.Path;


public interface GameEventController extends EventController {

    void startApplication();

    //void startApplicationWithLoadedGame(Path path);

    void newGame();

    void save();

    void saveAs();

    void load();

    void quit();

    void setCurrentPath(String path);

    boolean isPresentPath();

    boolean hasSavedChanges();

    void refreshBoard();
    // add all the relevant missing behaviours
    // ...

}
