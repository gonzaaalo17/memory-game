package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.GameEventController;
import ch.supsi.memory.frontend.view.dialog.InfoDialogView;
import java.nio.file.Path;
import java.util.Optional;

/*
 * this command permits the user choose the location to save the game
 * the receiver execute the command,the InfoDialogView ensure the view
 * of the user at the moment to decide (depending if we use CLI or GUI)
 */

public class SaveAsCommand implements Command {
    private final GameEventController receiver;
    //private final InfoDialogView dialogView;

    private Path path;

    public SaveAsCommand(GameEventController receiver/*, InfoDialogView dialogView*/) {
        this.receiver = receiver;
        //this.dialogView = dialogView;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    @Override
    public void execute() {
//        Optional<Path> path = dialogView.chooseSavePath();
//        path.ifPresent(receiver::saveAs);
        if (path != null){
            receiver.setCurrentPath(path.toString());
            receiver.saveAs();
        }


    }
}