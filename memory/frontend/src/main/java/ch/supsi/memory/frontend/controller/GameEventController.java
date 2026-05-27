package ch.supsi.memory.frontend.controller;

public interface GameEventController extends EventController {

    void startApplication();

    //void startApplicationWithLoadedGame(Path path);

    void newGame();

    void save();

    void load();

    void quit();
    // add all the relevant missing behaviours
    // ...

}
