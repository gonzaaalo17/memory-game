package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.view.dialog.AlertDialog;
import ch.supsi.memory.frontend.view.dialog.InfoDialogView;
import ch.supsi.memory.frontend.view.dialog.InfoDialog;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import java.nio.file.Path;
import java.util.Optional;

import java.io.File;

/**
 * JavaFX implementation of the InfoDialogView interface.
 * It provides the concrete dialog logic used by Commands (QuitCommand, NewGameCommand,
 * LoadCommand, SaveAsCommand) to interact with the user outside the main view hierarchy.
 *
 * Implements four dialog types:
 * - show(InfoDialog): displays an informational Alert (About, Help) using INFORMATION type.
 * - show(AlertDialog): displays a confirmation Alert and returns true if the user clicks OK.
 * - chooseOpenPath(): opens a FileChooser filtered to .json files for loading a saved game.
 * - chooseSavePath(): opens a FileChooser filtered to .json files for saving a game.
 *
 * All dialogs are blocking (showAndWait / showOpenDialog / showSaveDialog).
 */

public class InfoDialogViewFxml implements InfoDialogView {
    private static InfoDialogViewFxml myself;

    public static InfoDialogViewFxml getInstance() {
        if (myself == null) {
            myself = new InfoDialogViewFxml();
        }

        return myself;
    }

    @Override
    public void show(InfoDialog dialog) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(dialog.getTitle());
        alert.setHeaderText(null);
        alert.setContentText(dialog.getMessage());
        alert.showAndWait();
    }

    @Override
    public boolean show(AlertDialog alert) {
        Alert alertPopUp = new Alert(Alert.AlertType.CONFIRMATION);
        alertPopUp.setTitle(alert.getTitle());
        alertPopUp.setContentText(alert.getMessage());
        return alertPopUp.showAndWait()
                .filter(btn -> btn == ButtonType.OK)
                .isPresent();
    }
}