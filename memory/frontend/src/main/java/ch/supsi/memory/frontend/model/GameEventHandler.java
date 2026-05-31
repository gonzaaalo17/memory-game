package ch.supsi.memory.frontend.model;

import java.nio.file.Path;

public interface GameEventHandler extends EventHandler {

    boolean startApplication();

    //void startApplicationWithLoadedGame(Path path);

    boolean newGame();

    boolean save();

    boolean saveAs();

    boolean load();

    boolean quit();

    void setCurrentPath(String path);

    boolean isPresentPath();


}
