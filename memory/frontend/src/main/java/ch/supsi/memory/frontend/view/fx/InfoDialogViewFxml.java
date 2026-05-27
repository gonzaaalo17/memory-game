package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.view.dialog.InfoDialogView;
import ch.supsi.memory.frontend.view.dialog.InfoDialog;
import javafx.scene.control.*;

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
}