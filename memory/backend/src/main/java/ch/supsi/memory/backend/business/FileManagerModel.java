package ch.supsi.memory.backend.business;

import ch.supsi.memory.backend.application.FileManagerBusinessInterface;
import ch.supsi.memory.backend.application.SavedGame;
import ch.supsi.memory.backend.dataaccess.FileManager;

import java.io.IOException;
import java.nio.file.Path;

public class FileManagerModel implements FileManagerBusinessInterface {

    private static FileManagerModel myself;

    private final FileManager fileManager;

    private FileManagerModel() {
        this.fileManager = FileManager.getInstance();
    }

    public static FileManagerModel getInstance() {

        if (myself == null) {
            myself = new FileManagerModel();
        }

        return myself;
    }

    @Override
    public void saveGame(Path path, SavedGame savedGame) throws IOException {
        this.fileManager.saveGame(path, savedGame);
    }

    @Override
    public SavedGame loadGame(Path path) throws IOException, ClassNotFoundException {
        return this.fileManager.loadGame(path);
    }
}
