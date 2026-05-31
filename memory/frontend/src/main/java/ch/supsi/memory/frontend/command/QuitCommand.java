package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;
import ch.supsi.memory.frontend.view.dialog.*;

/*
 * this QuitCommand uses the receiver to actually execute
 * the command in the game,but InfoDialogView is the class that
 * ensure the user actually wants to do it even if he has
 * unsaved changes
 */

public class QuitCommand implements Command {
    private final GameEventController receiver;
    //private final InfoDialogView dialogView;

    public QuitCommand(GameEventController receiver/*, InfoDialogView dialogView*/) {
        this.receiver = receiver;
        /*this.dialogView = dialogView;*/
    }

    @Override
    public void execute() {
//        if (receiver.hasSavedChanges()) {
//            receiver.quit();
//        } else {
//            if (dialogView.show(new AlertDialog())) {
//                receiver.quit();
//            }
//        }
        receiver.quit();
    }
}