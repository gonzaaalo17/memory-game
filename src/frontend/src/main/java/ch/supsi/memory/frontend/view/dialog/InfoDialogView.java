package ch.supsi.memory.frontend.view.dialog;

import java.nio.file.Path;
import java.util.Optional;

/*
 * this interface permits creating one classes for every VIEW method
 * so in this project the CLI mode has its own class (who implements
 * this interface) to show the different dialogs and filechoosers
 * using terminal and the GUI the same but using
 */

public interface InfoDialogView {
    void show(InfoDialog dialog);
    boolean show(AlertDialog alert);
//    Optional<Path> chooseOpenPath();
//    Optional<Path> chooseSavePath();
}