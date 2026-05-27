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
import javafx.scene.control.Button;
import javafx.scene.control.ToolBar;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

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

        saveButton.setDisable(true);

        //Part of translations
        newButton.setText(super.translationEventController.getTranslation("label.newGame"));
        saveButton.setText(super.translationEventController.getTranslation("label.save"));

        eventHandlers.put(GameEvent.NEW_GAME,   this::onNewGame);
        eventHandlers.put(GameEvent.GAME_SAVED, this::onGameSaved);
        eventHandlers.put(GameEvent.LOAD_GAME,  this::onLoad);
        eventHandlers.put(GameEvent.QUIT_GAME,  this::onQuit);
    }

    private void createBehaviour(HashMap<String, Command> commands) {
        // TODO: collega tutti gli altri bottoni

        // new
        this.newButton.setOnAction(event -> commands.get("newGame").execute());

        // save
        this.saveButton.setOnAction(event -> commands.get("saveGame").execute());

        // add event handlers for all necessary menu items
        // ...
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
