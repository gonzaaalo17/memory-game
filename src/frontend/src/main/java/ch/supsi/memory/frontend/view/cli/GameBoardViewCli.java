package ch.supsi.memory.frontend.view.cli;

import ch.supsi.memory.frontend.command.Command;
import ch.supsi.memory.frontend.controller.GameController;
import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.PlayerEventController;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.model.PlayerEventHandler;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.ControlledView;

import java.util.HashMap;

public class GameBoardViewCli extends AbstractDataView implements ControlledView {

    private static GameBoardViewCli myself;

    private PlayerEventController gameController;
    private GameModel gameModel;

    private GameBoardViewCli(){
        gameController = GameController.getInstance();
    }

    public static GameBoardViewCli getInstance(){
        if (myself == null)
            myself = new GameBoardViewCli();

        return myself;
    }

    @Override
    public void initialize(HashMap<String, Command> commands, AbstractModel model) {
//        eventHandlers.put(GameEvent.NEW_GAME,     () -> { setGridDisabled(false); refreshBoard(); });
//        eventHandlers.put(GameEvent.LOAD_GAME,    () -> { setGridDisabled(false); refreshBoard(); });
//        eventHandlers.put(GameEvent.QUIT_GAME,    () -> setGridDisabled(true));
//        eventHandlers.put(GameEvent.CARD_FLIPPED, () -> refreshBoard());
        this.gameModel = (GameModel) model;

        //this.createBehaviour(commands);

        eventHandlers.put(GameEvent.NEW_GAME, this::printBoard);
        eventHandlers.put(GameEvent.LOAD_GAME, this::printBoard);
        eventHandlers.put(GameEvent.CARD_FLIPPED, this::printBoard);
        eventHandlers.put(GameEvent.REFRESH, this::printBoard);
        //eventHandlers.put(GameEvent.BACK_IN_GAME, this::printBoard); (volevo crearlo perchè dalle impostazioni se faccio back non mi ristampa la board ma fa niente)
    }


    private void printBoard(){
        System.out.println("+---+---+---+---+---+---+");

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 6; j++) {
                char value = gameModel.getCardValue(i, j);
                if(value == '?')
                    System.out.printf("| \u001B[31m%c\u001B[0m ", value);
                else
                    System.out.printf("| \u001B[36m%c\u001B[0m ", value);
            }
            System.out.println("|");
            System.out.println("+---+---+---+---+---+---+");
        }
    }

    //Non necessario chiama automaticamente quello sopra
    @Override
    public void update(GameEvent event) {
        super.update(event);
    }
}
