package ch.supsi.memory.frontend.controller;

import ch.supsi.memory.backend.application.InvalidPreferencesException;
import ch.supsi.memory.frontend.model.GameModel;

import java.nio.file.Path;

/*
 * this class manage all the game events in the game deciding what to do
 * in case the failed or not,and they communicate it to the eventBus
 */

public class GameController extends AbstractController implements GameEventController, PlayerEventController{

    //Singleton
    private static GameController myself;

    //Model
    final private GameModel gameModel;

    TranslationEventController translationEventController;

    //Constructor
    private GameController() {
        this.gameModel = GameModel.getInstance();
        this.translationEventController = TranslationController.getInstance();
    }

    //Singleton
    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }

        return myself;
    }

    // l ho dovuto mettere qui bro perche se catturavo qua l exception allora
    // qui potevo chiamare anche quit,cosa che non potevo da model
    // però mi dice che questo metodo non andrebbe bene per la tua CLI
    // Commento fatto da gianni, ci doveva essere try e catch e invalid
    @Override
    public void startApplication() {
        if(this.gameModel.startApplication())
            this.publish(GameEvent.START);
        else {
            System.err.println(translationEventController.getTranslation("label.errorPreferences"));
            this.quit();
        }
    }

    //GameEventController Methods
    //Questi metodi usano il model che poi chiama il suo backend che ha istanziato
    @Override
    public void newGame() {
        // finally i say to the gamemodel to start a newGame
        if(this.gameModel.newGame())
            this.publish(GameEvent.NEW_GAME);
        else
            System.err.println(translationEventController.getTranslation("label.errorNewgame"));
    }

    @Override
    public void save() {
        // TODO: write all the logics to permit save the game
        if(this.gameModel.save())
            this.publish(GameEvent.GAME_SAVED);
        else {
            System.err.println(translationEventController.getTranslation("label.errorSave"));
        }
    }

    @Override
    public void saveAs() {
        if(this.gameModel.saveAs())
            this.publish(GameEvent.GAME_SAVED);
        else {
            System.err.println(translationEventController.getTranslation("label.errorSave"));
        }
    }

    @Override
    public void load() {
        if (this.gameModel.load()) {
            this.publish(GameEvent.LOAD_GAME);
            if (this.gameModel.isGameFinished()) {
                this.publish(GameEvent.LOAD_WINGAME);
                this.publish(GameEvent.GAME_FINISHED);
            }
        } else {
            System.err.println(translationEventController.getTranslation("label.errorLoad"));
        }
    }

    @Override
    public void quit() {
        if(this.gameModel.quit())
            this.publish(GameEvent.QUIT_GAME);
    }


    //PlayerEventController Methods
    @Override
    public void flip(int[] coords) {
        if (this.gameModel.flip(coords)) {
            this.publish(GameEvent.CARD_FLIPPED);
            if (this.gameModel.isGameFinished()) {
                this.publish(GameEvent.GAME_FINISHED);
            }
        } else {
            this.publish(GameEvent.INVALID_FLIP);
        }
    }

    @Override
    public boolean hasSavedChanges() {
        return this.gameModel.hasSavedChanges();
    }

    @Override
    public void setCurrentPath(String path) {
        this.gameModel.setCurrentPath(path);
    }

    @Override
    public boolean isPresentPath() {
        return this.gameModel.isPresentPath();
    }

    public void refreshBoard(){
        this.publish(GameEvent.REFRESH);
    }
}
