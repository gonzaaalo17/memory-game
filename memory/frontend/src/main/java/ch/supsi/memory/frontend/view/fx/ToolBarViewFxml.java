package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.command.Command;
import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.GameEventController;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.ControlledFxView;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ToolBar;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

/**
 * View responsible for rendering the quick-access toolbar below the menu bar.
 * It exposes two buttons: New Game and Save.
 *
 * It mirrors the save-enable logic of MenuBarViewFxml but only for the Save button,
 * since the toolbar does not expose a SaveAs action:
 * - On NEW_GAME: save is disabled (no file path exists yet).
 * - On GAME_SAVED or LOAD_GAME: save is enabled.
 * - On QUIT_GAME: save is disabled.
 *
 * All user interactions are delegated to Command objects received at initialization.
 * Button labels are set via TranslationController to support multiple languages.
 */

public class ToolBarViewFxml extends AbstractDataView implements ControlledFxView {

    private static ToolBarViewFxml myself;

    private GameEventController gameEventController;
    private GameModel gameModel;

    @FXML
    private ToolBar toolBar;

    @FXML
    private Button newButton;
    @FXML
    private Button saveButton;

    private ToolBarViewFxml() {}

    public static ToolBarViewFxml getInstance() {
        if (myself == null) {
            myself = new ToolBarViewFxml();

            try {
                URL fxmlUrl = ToolBarViewFxml.class.getResource("/toolbar.fxml");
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
        this.createBehaviour(commands);
        this.gameModel = (GameModel) model;


        eventHandlers.put(GameEvent.START,      this::onStart);
        eventHandlers.put(GameEvent.NEW_GAME,   this::onNewGame);
        eventHandlers.put(GameEvent.GAME_SAVED, this::onGameSaved);
        eventHandlers.put(GameEvent.LOAD_GAME,  this::onLoad);
        eventHandlers.put(GameEvent.QUIT_GAME,  this::onQuit);
        eventHandlers.put(GameEvent.GAME_FINISHED, () -> saveButton.setDisable(true));
    }

    private void createBehaviour(HashMap<String, Command> commands) {
        this.newButton.setOnAction(event -> commands.get("newGame").execute());

        // save
        this.saveButton.setOnAction(event -> commands.get("saveGame").execute());

        // add event handlers for all necessary menu items
        // ...
    }

    @Override
    public void onStart() {
        saveButton.setDisable(true);
        newButton.setText(super.translationEventController.getTranslation("label.newGame"));
        saveButton.setText(super.translationEventController.getTranslation("label.save"));
    }

    private void onNewGame() {
        // Save requires an existing file path, which doesn't exist on a new game
        saveButton.setDisable(true);
    }

    private void onGameSaved() {
        // A file now exists, Save can overwrite it directly from this point on
        saveButton.setDisable(false);
    }

    private void onLoad() {
        // The loaded file becomes the current save path, Save can overwrite it directly
        saveButton.setDisable(false);
    }

    private void onQuit() {
        // No active game, Save makes no sense
        saveButton.setDisable(true);
    }

    @Override
    public Node getNode() {
        return this.toolBar;
    }



    /*
    @Override
    public void update(GameEvent event) {
        // get your data from the model, if needed
        // then update this view here
        System.out.println(this.getClass().getSimpleName() + " updated on..." + System.currentTimeMillis());
    }
    */
}
