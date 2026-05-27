package ch.supsi.memory.frontend.controller;

import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.view.DataView;

import java.util.List;

public class GameController extends AbstractController implements GameEventController, PlayerEventController{

    //Singleton
    private static GameController myself;

    //Model
    final private GameModel gameModel;

    //Constructor
    private GameController() {
        this.gameModel = GameModel.getInstance();
    }

    //Singleton
    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }

        return myself;
    }


    @Override
    public void startApplication() {
        this.gameModel.startApplication();
    }

    //GameEventController Methods
    //Questi metodi usano il model che poi chiama il suo backend che ha istanziato
    @Override
    public void newGame() {
        // TODO: write all the logics to permit a new Game

        // finally i say to the gamemodel to start a newGame
        this.gameModel.newGame();
        // then update your views
        this.publish(GameEvent.NEW_GAME);
    }

    @Override
    public void save() {
        // TODO: write all the logics to permit save the game


        this.gameModel.save();
        // then update your views
        this.publish(GameEvent.GAME_SAVED);
    }

    @Override
    public void load() {
        // TODO: write all the logics to load a game

        this.gameModel.load();
        this.publish(GameEvent.LOAD_GAME);
    }

    @Override
    public void quit() {
        // TODO: write all the logics to quit a game

        this.gameModel.quit();
        this.publish(GameEvent.QUIT_GAME);
    }

    // add all the relevant methods to handle all those defined by the GameEventHandler interface
    // ...


    //PlayerEventController Methods
    @Override
    public void flip(int[] coords) {
        if (this.gameModel.flip(coords)) {
            this.publish(GameEvent.CARD_FLIPPED);
        } else {
            // TODO: QUA DEVO CAPIRE COME DETERMINARE SE LA CARTA CHE HO GIRATO è MATCH,NON-MATCH,JUST FLIPPED O
            //  WRONG-FLIPPED (OSSIA CHE NON SI POTEVA GIRARE PERCHE ERA GIA GIRATA/MATCHATA)
            return;
        }
    }
}
