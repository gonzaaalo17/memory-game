package ch.supsi.memory.backend.application;

import java.io.IOException;
import java.nio.file.Path;

public interface FileManagerBusinessInterface {

    void saveGame(Path path, SavedGame savedGame) throws IOException;

    SavedGame loadGame(Path path) throws IOException, ClassNotFoundException;

}
