package ch.supsi.memory.frontend.model;

import ch.supsi.memory.backend.application.GameController;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

import java.io.IOException;
import java.nio.file.Path;
import ch.supsi.memory.backend.application.InvalidPreferencesException;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

import java.io.IOException;
import java.nio.file.Path;

// TODO: add some fields and methods to permit all the view interrogate him during their update method

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler{
    // singleton
    private static GameModel myself;

    //backend link
    final private GameController backend;

    private int[] lastFlippedCell;

    private Path currentSavePath = Path.of("");

    //Constructor
    protected GameModel() {
        super();
        this.backend = GameController.getInstance();
    }

    public static GameModel getInstance() {
        if (myself == null) {
            myself = new GameModel();
        }

        return myself;
    }

    @Override
    public boolean startApplication() {
        try {
            this.backend.startApplication();
            return true;
        } catch (InvalidPreferencesException e){
            return false;
        }
    }

    @Override
    public boolean newGame() {
        try {
            this.backend.initGame();
        } catch (ClusterSizeException e) {
            return false;
        }
        this.currentSavePath = Path.of("");
        return true;
    }

    @Override
    public boolean save() {
        try {
            this.backend.saveGame(this.currentSavePath);
            return true;
        } catch (IOException e){
            return false;
        }
    }

    //usa il backend per performare l'operazione
    @Override
    public boolean saveAs() {
        //this.currentSavePath = path;
        try {
            this.backend.saveGame(currentSavePath);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public boolean load() {
        try {
            this.backend.startApplicationWithLoadedGame(this.currentSavePath);
            return true;
        }catch (ClusterSizeException | IOException | ClassNotFoundException | IllegalStateException e){
            return false;
        }
    }

    @Override
    public boolean quit() {
        return true;
    }


    @Override
    public boolean flip(int[] coords) {
        // set last flipped cell
        this.lastFlippedCell = new int[] {coords[0], coords[1]};

        // return
        return this.backend.flip(coords);
    }

    public boolean isGameFinished() {
        return this.backend.isGameFinished();
    }


    @Override
    public char getCardValue(int row, int col) {
        return this.backend.getCardValue(new int[]{row, col});
    }

    public boolean hasSavedChanges() {
        return this.backend.hasSavedChanges();
    }

    @Override
    public void setCurrentPath(String path){
        this.currentSavePath = Path.of(path);
    }

    @Override
    public boolean isPresentPath(){
        return !this.currentSavePath.toString().isEmpty();
    }
}
