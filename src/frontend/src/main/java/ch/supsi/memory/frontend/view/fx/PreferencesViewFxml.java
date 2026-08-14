package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.command.ChangeClusterCommand;
import ch.supsi.memory.frontend.command.ChangeLanguageCommand;
import ch.supsi.memory.frontend.command.Command;
import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.PreferencesModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.ControlledFxView;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * View responsible for rendering the preferences dialog window.
 * It is displayed as a modal stage (APPLICATION_MODAL) and contains:
 * - A ComboBox for selecting the application language.
 * - A ComboBox for selecting the cluster size (number of cards per group).
 * - Save and Cancel buttons.
 *
 * Changes are not applied immediately: each ComboBox selection adds a pending
 * Command (ChangeLanguageCommand or ChangeClusterCommand) to a list.
 * On Save, all pending commands are executed at once and the stage closes.
 * On Cancel, pending commands are discarded and the stage closes.
 *
 * Note: preference changes take effect only after restarting the application,
 * as they are loaded once at startup from the preferences file.
 *
 * ComboBoxes are populated and labels are translated on the START event via onStart().
 */

public class PreferencesViewFxml extends AbstractDataView implements ControlledFxView {

    private static PreferencesViewFxml myself;

    private PreferencesModel preferencesModel;
    private Stage stage;
    private final List<Command> pendingCommands = new ArrayList<>();
    private final List<Runnable> resetActions = new ArrayList<>();


    //Composizione della view
    @FXML private VBox preferences;

    @FXML private Label languageLabel;
    @FXML private ComboBox<String> languageComboBox;

    @FXML private Label clusterSizeLabel;
    @FXML private ComboBox<Integer> clusterSizeComboBox;

    @FXML private Label coldReloadLabel;

    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private PreferencesViewFxml() {}

    public static PreferencesViewFxml getInstance() {
        if (myself == null) {
            myself = new PreferencesViewFxml();

            try {
                URL fxmlUrl = PreferencesViewFxml.class.getResource("/preferences.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize(HashMap<String, Command> commands, AbstractModel model) {
        this.preferencesModel = (PreferencesModel) model;
        this.createBehaviour(commands);
        this.stage = new Stage();
        this.stage.setScene(new Scene(preferences));
        this.stage.initModality(Modality.APPLICATION_MODAL);

        eventHandlers.put(GameEvent.START, this::onStart);
    }

    private void populateComboBoxes() {
        languageComboBox.getItems().addAll(preferencesModel.getAllowedLanguages());

        for (int size : preferencesModel.getAllowedClusterSizes()) {
            clusterSizeComboBox.getItems().add(size);
        }

        languageComboBox.setValue(preferencesModel.getLanguageUsed());
        clusterSizeComboBox.setValue(preferencesModel.getClusterSize());
    }

    private void createBehaviour(HashMap<String, Command> commands) {

        // everytime the user changes the option the pending command is added to the list
        this.languageComboBox.setOnAction(e -> {
            ChangeLanguageCommand cmd = (ChangeLanguageCommand) commands.get("changeLanguage");
            cmd.setLanguage(languageComboBox.getValue());
            // it removes if there's a new command
            pendingCommands.removeIf(c -> c instanceof ChangeLanguageCommand);
            pendingCommands.add(cmd);
            System.out.println("CAMBIO LINGUA");
        });
        resetActions.add(() -> languageComboBox.getSelectionModel().clearSelection());

        this.clusterSizeComboBox.setOnAction(e -> {
            ChangeClusterCommand cmd = (ChangeClusterCommand) commands.get("changeClusterSize");
            cmd.setCluster(clusterSizeComboBox.getValue());
            pendingCommands.removeIf(c -> c instanceof ChangeClusterCommand);
            pendingCommands.add(cmd);
            System.out.println("CAMBIO CLUSTER");
        });
        resetActions.add(() -> clusterSizeComboBox.getSelectionModel().clearSelection());

        // when the save button is clicked all the pending commands are executed
        this.saveButton.setOnAction(e -> {
            pendingCommands.forEach(Command::execute);
            pendingCommands.clear();
            this.stage.close();
        });

        this.cancelButton.setOnAction(e -> {
            pendingCommands.clear();
            populateComboBoxes();
            this.stage.close();
        });
    }

    @Override
    public void onStart() {
        languageLabel.setText(translationEventController.getTranslation("label.languages"));
        clusterSizeLabel.setText(translationEventController.getTranslation("label.clusters"));
        coldReloadLabel.setText(translationEventController.getTranslation("label.coldReload"));
        saveButton.setText(translationEventController.getTranslation("label.save"));
        cancelButton.setText(translationEventController.getTranslation("label.cancel"));
        this.stage.setTitle(translationEventController.getTranslation("label.preferences"));
        this.populateComboBoxes();
    }

    public void show() {
        this.stage.show();
    }


    @Override
    public Node getNode() {
        return this.preferences;
    }

    // i dont really know what this method is supposed to do here,cause the preferences view has no views
    // to update but anyways the interface obligate us to implement the method update(),so i dont know if
    // keep it empty or just create an interface only for this class,i have to ask to the professor
    // i think the most usable think is update the comboboxes with the actual values in the preferences file
    /*
    @Override
    public void update(GameEvent event) {
        // dialogo statico, niente da aggiornare
    }
    */
}