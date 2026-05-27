package ch.supsi.memory.backend.dataaccess;

import ch.supsi.memory.backend.application.SavedGame;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class FileManager {
    /**
     * This class will be responsible for coordinating the file management:
     * - Load a saved game
     * - Save a started game
     *
     * This data will be gone through GameCOntroller, which will delegate logic tasks on GameModel.
     */

    private static FileManager myself;
    private final Path defaultPath;
    private SerializerInterface serializer;
    String currentUserHome;

    protected FileManager() {
        currentUserHome = System.getProperty("user.home");
        this.defaultPath = Paths.get(currentUserHome, "Memory", "Saved Games", "savedGame.json");
        this.serializer = new Serializer();
    }

    public static FileManager getInstance() {
        if (myself == null) {
            myself = new FileManager();
        }
        return myself;
    }
    
    public void saveGame(Path path, SavedGame savedGame) throws IOException {
        /**
        * Board, Card and Cluster have been made serializable.
        * Basically this method serializes SavedGame object with Board and preferences through Serializer object.
        * And stores it into path received from frontend.
        * If there is no path received, it is stored in default location, Saved Games dir.
        */

        if (path == null) {
            path = this.defaultPath;
        }

        String json = this.serializer.serialize(savedGame);
        Files.writeString(path, json);
    }

    public SavedGame loadGame(Path path) throws IOException, ClassNotFoundException {
        /**
         * This method does the opposite, deserializes the file through Serializer object in the path got
         * from the frontend and returns it as a SavedGame object to GameController.
         */

        String json = Files.readString(path);
        SavedGame savedGame = this.serializer.deserialize(json);

        return savedGame;
    }
}
