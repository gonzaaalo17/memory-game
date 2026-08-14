package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.view.dialog.InfoDialog;
import ch.supsi.memory.frontend.view.dialog.InfoDialogView;

/*
 * this command permits the user visualize the InfoDialog,but before
 * we need to set it (similar to the changeLanguageCommand)
 */

public class ShowInfoDialogCommand implements Command {
    final private InfoDialogView receiver;
    private InfoDialog dialog;

    public ShowInfoDialogCommand(InfoDialogView receiver) {
        this.receiver = receiver;
    }

    public void setDialog(InfoDialog dialog){
        this.dialog = dialog;
    }

    @Override
    public void execute() {
        receiver.show(dialog);
    }
}