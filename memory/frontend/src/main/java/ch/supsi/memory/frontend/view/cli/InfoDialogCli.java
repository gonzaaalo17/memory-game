package ch.supsi.memory.frontend.view.cli;

import ch.supsi.memory.frontend.view.dialog.InfoDialogView;
import ch.supsi.memory.frontend.view.dialog.InfoDialog;

public class InfoDialogCli implements InfoDialogView {
    private static InfoDialogCli myself;

    public static InfoDialogCli getInstance() {
        if (myself == null) {
            myself = new InfoDialogCli();
        }

        return myself;
    }

    @Override
    public void show(InfoDialog dialog) {
        System.out.println("=== " + dialog.getTitle() + " ===");
        System.out.println(dialog.getMessage());
    }
}