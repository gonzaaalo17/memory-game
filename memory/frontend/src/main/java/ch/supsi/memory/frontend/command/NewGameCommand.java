package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;
import ch.supsi.memory.frontend.view.dialog.*;

/*
 * this NewGameCommand uses the receiver to actually execute
 * the command in the game,but InfoDialogView is the class that
 * ensure the user actually wants to do it even if he has
 * unsaved changes
 */

public class NewGameCommand implements Command{
    private final GameEventController receiver;
    //private final InfoDialogView dialogView;

    public NewGameCommand(GameEventController receiver/*, InfoDialogView dialogView*/) {
        this.receiver = receiver;
        //this.dialogView = dialogView;
    }

    @Override
    public void execute() {
//        if (receiver.hasSavedChanges()) {
//            receiver.newGame();
//        } else {
//            if (dialogView.show(new AlertDialog())) {
//                this.receiver.setCurrentPath("");
//                receiver.newGame();
//            }
//        }
        this.receiver.setCurrentPath("");
        receiver.newGame();
    }
}
