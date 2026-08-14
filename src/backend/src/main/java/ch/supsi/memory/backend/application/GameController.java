package ch.supsi.memory.backend.application;

import ch.supsi.memory.backend.business.Board;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.business.GameModel;
import ch.supsi.memory.backend.business.FileManagerModel;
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
    private FileManagerBusinessInterface fileManager;
    private PreferencesController preferencesController;

    protected GameController() {
        gameModel = GameModel.getInstance();
        fileManager = FileManagerModel.getInstance();
        preferencesController = PreferencesController.getInstance();
    }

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
    /*private void getGameModelInstance(int clusterSize) {
        this.gameModel = GameModel.getInstance(clusterSize);
    }

    private void getFileManagerInstance() {
        this.fileManager = FileManagerModel.getInstance();
    }

    private void getPreferencesControllerInstance() {
        this.preferencesController = PreferencesController.getInstance();
    }*/

    /**
     * Delegates task on FileManager and fileManager on UserPreferences.
     */
    private void loadPreferences() throws IOException, InvalidLanguageException, ClusterSizeException {
        this.preferencesController.loadPreferences();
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
        //this.getFileManagerInstance();

        Board currentBoard = this.gameModel.saveBoardState();

        SavedGame savedGame = new SavedGame(
            currentBoard,
            this.gameModel.getClusterSize()
        );

        // Normalize board means flip each card that is Flipped but not matched
        // if we dont do that in the file that we will load could be some cards
        // that are flipped up but not matched to each other
        savedGame.normalizeBoard();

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

    //Make a new game (doesn't matter if there is a game in working)
    public void initGame() throws ClusterSizeException {
        this.gameModel.initGame(this.preferencesController.getClusterSize());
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

        // Here I have eliminated check on Unsaved changes as frontend does that already

        // Instance file manager
        //this.getFileManagerInstance();

        SavedGame loadedGame;
        loadedGame = loadGame(path);

        // Apply user preferences from loaded game
        int clusterSize = loadedGame.getClusterSize();
        Board loadedBoard = loadedGame.getBoard();

        // Resets instance so that clusterSize changes - static method as we need to reset singleton
        //GameModel.resetInstance();

        if (loadedBoard.getRows() != 8 || loadedBoard.getColumns() != 6)
            throw new IllegalStateException();

        // Instance gameModel class with new cluster size
        //this.getGameModelInstance(clusterSize);

        // Put loaded board on new instance
        this.gameModel.loadBoardAndCluster(loadedBoard, clusterSize);

        // Starts game
        //this.initGame();
    }

    public void startApplication() {
        //This method only load the preferences from the preferences file
        try {
            // Read preferences to get clsuterSize
            this.loadPreferences();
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
    public boolean hasSavedChanges() {
        if (this.gameModel.hasUnsavedChanges()){
            return false;
        }
        return true;
    }

    // Frontend needs to check this on every flip to see when to finish game
    // Has to:
    // 1. gameCOntroller.flip()
    // 2. gameController.isGameFinished() - checks it in real time
    public boolean isGameFinished() {
        return gameModel.isGameFinished();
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
