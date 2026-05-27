package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;

public class NewGameCommand implements Command{
    final private GameEventController receiver;

    public NewGameCommand(GameEventController receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.newGame();
    }
}
