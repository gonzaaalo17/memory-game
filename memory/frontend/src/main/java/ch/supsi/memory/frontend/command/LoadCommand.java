package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;
import ch.supsi.memory.frontend.view.dialog.*;

import java.nio.file.Path;
import java.util.Optional;

/*
 * this load command uses the receiver to actually execute
 * the command in the game,but InfoDialogView is the class that
 * ensure the user actually wants to do it even if he has
 * unsaved changes
 */

public class LoadCommand implements Command {
    private final GameEventController receiver;
    //private final InfoDialogView dialogView;

    private Path path;

    public LoadCommand(GameEventController receiver/*, InfoDialogView dialogView*/) {
        this.receiver = receiver;
        //this.dialogView = dialogView;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    @Override
    public void execute() {
//        if (!receiver.hasSavedChanges()) {
//            if (!dialogView.show(new AlertDialog())) {
//                return;
//            }
//        }

        if (path != null) {
            this.receiver.setCurrentPath(path.toString());
            this.receiver.load();
        }

    }
}