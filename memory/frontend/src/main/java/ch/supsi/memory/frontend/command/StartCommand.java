package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;

public class StartCommand implements Command{

    private GameEventController receiver;

    public StartCommand(GameEventController receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.startApplication();
    }
}
