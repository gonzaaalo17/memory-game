package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.business.GameModel;
import ch.supsi.memory.backend.dataaccess.FileManager;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;

import java.io.IOException;
import java.nio.file.Path;

public class GameController {
    /**
     * This class will act as an intermediator between frontend and GameModel and between FileManager and GameModel.
     * In the context of Game Logic, will retrieve clusterSize from FileManager and will instance GameModel with this value.
     */

    private static GameController myself;
    private GameBusinessInterface gameModel;
    private FileManager fileManager;
    private PreferencesController preferencesController;
    private PreferencesBusinessInterface preferences;

    protected GameController() {}

    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }
        return myself;
    }

    /**
     * gameModel and fileManager are instanced using these methods, as they are instanced in startApplication()
     * instead of in constructor. This is because they have to be instanced in a certain order, as gameModel has
     * to be instance once we have the clusterSize, which is retrieved from fileManager.
     */
    private void getGameModelInstance(int clusterSize) {
        this.gameModel = GameModel.getInstance(clusterSize);
    }

    private void getFileManagerInstance() {
        this.fileManager = FileManager.getInstance();
    }

    private void getPreferencesControllerInstance() {
        this.preferencesController = PreferencesController.getInstance();
    }

    /**
     * Delegates task on FileManager and fileManager on UserPreferences.
     */
    private PreferencesBusinessInterface loadPreferences() throws IOException, InvalidLanguageException, ClusterSizeException {
        return this.preferencesController.loadPreferences();
    }

    /**
     * Upon call from frontend (probably user will see a filechooser so path is going to be retreived
     * from it and given to this function). Then, it will get current Board object from gameModel when a game is started.
     * Using the board and current user preferences will create a SavedGame object and will be given to fileManager.
     * Filemanager will serialize the object and will store it in given location.
     * If no given location, will store it to default path 
     * @throws IOException 
     */
    public void saveGame(Path path) throws IOException {
        // Instance file manager
        this.getFileManagerInstance();

        Board currentBoard = this.gameModel.saveBoardState();

        SavedGame savedGame = new SavedGame(
            currentBoard,
            this.preferences.getClusterSize()
        );

        this.fileManager.saveGame(path, savedGame);

    }

    /**
     * This method is called from startApplicationwithLoadedFile method.
     * Basically receives path from frontend, calls filemanager to deserialize the file 
     * on that path and returns the object (a SavedGame object)
     */
    private SavedGame loadGame(Path path) throws ClassNotFoundException, IOException {
        SavedGame loadedGame = this.fileManager.loadGame(path);
        return loadedGame;
    }

    /**
     * Delegates task on gameModel. To be used at start of a game.
     */
    private void initGame() throws ClusterSizeException {
        this.gameModel.initGame();
    }

    public void startApplicationWithLoadedGame(Path path) throws ClusterSizeException, ClassNotFoundException, IOException {
        /**
        * The idea here is that the user can load a file at any moment of the runtime of the app,
        * not only at the beginning. In any case, since saved preferences have to be loaded. The app
        * would need a reset and the board would need to be built again with loaded clusterSize. 
        * Therefore, a method is needed to reset the game and overwrite current board with loaded board.
        * This method gets the loaded board from file system, resets the gameModel instance with new preferences
        * and starts new game with loaded board, which will overwrite previous board. Maybe an intermediate step
        * in frontend is needed to warn the user to save the curtrent board first, before loading a new one.
        * 
        * As said, this method can be called at any time of runtime, not necessarily at the beginning.
        */
        
        // First step is to see if there are no changes left to save
        if (this.gameModel.hasUnsavedChanges()) {
            throw new UnsavedGameException(); // Notify frontend to warn user to save changes
        }

        // Instance file manager
        this.getFileManagerInstance();

        SavedGame loadedGame;
        loadedGame = loadGame(path);

        // Apply user preferences from loaded game
        int clusterSize = loadedGame.getClusterSize();
        Board loadedBoard = loadedGame.getBoard();

        // Resets instance so that clusterSize changes - static method as we need to reset singleton
        GameModel.resetInstance();

        // Instance gameModel class with new cluster size
        this.getGameModelInstance(clusterSize);

        // Put loaded board on new instance
        this.gameModel.loadBoard(loadedBoard);

        // Starts game
        this.initGame();
    }

    public void startApplication() {
        /**
         * This method is still not yet completed and needs refactor probably. Specially for
         * what to do with language and how to manage startup with loaded file.
         *
         * But the idea is that it initializes the application at startup.
         * This method is intended to be called once by the frontend when the application starts.
         * It loads user preferences from the file system (cold reload), initializes the game model
         * with those preferences, and optionally loads a previously saved game state.
         * The method ensures that configuration changes (e.g., language, cluster size) are only
         * applied at application startup, requiring a restart to take effect.
         */

        // Instance preferencesController class
        this.getPreferencesControllerInstance();

        try {
            // Read preferences to get clsuterSize
            this.preferences = this.loadPreferences();
            int clusterSize = this.preferences.getClusterSize();

            // Instance gameModel class
            this.getGameModelInstance(clusterSize);

            // Starts game
            this.initGame();

        } catch (IOException | InvalidLanguageException | ClusterSizeException e) {
            /**
             * This is part of requirement 10: for corrupted preferences.
             * If correupted preferences are detected they are all wrapped into a common
             * exception with explainatory message and it is handled by frontend to close app.
             */

            throw new InvalidPreferencesException(e); // This has to be managed by frontend and close app
        }
    }

    // Method for frontend to know ifcan close app (logic explained in GameModel)
    // Part of requirement close app cleanly. 
    public boolean canCloseApplication() {
        if (this.gameModel.hasUnsavedChanges()){
            return false;
        }
        return true;
    }

    public boolean flip(int[] coords) {
        /**
         * When flip order is received from frontend, it calls directly the method in gameModel.
         * So basically, delegates task on gameModel.
         */
        return gameModel.flip(coords);
    }

    public char getCardValue(int[] coords){
        return gameModel.getCardValue(coords);
    }

    // For testing
    // TODO remove
    public Board debugGetBoard() {
        return ((GameModel) gameModel).saveBoardState();
    }

    // TODO remove
    public static void resetInstance() {
        myself = null;
    }
}
