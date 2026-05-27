package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;

public class QuitCommand implements Command {
    final private GameEventController receiver;
    
    public QuitCommand(GameEventController receiver) {
        this.receiver = receiver;
    }
    
    @Override
    public void execute() {
        receiver.quit();
    }
}