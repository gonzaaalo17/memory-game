package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.command.Command;
import ch.supsi.memory.frontend.command.ShowInfoDialogCommand;
import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.GameEventController;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.ControlledFxView;
import ch.supsi.memory.frontend.view.dialog.AboutDialog;
import ch.supsi.memory.frontend.view.dialog.HelpDialog;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

public class MenuBarViewFxml extends AbstractDataView implements ControlledFxView {

    private static MenuBarViewFxml myself;

    private GameEventController gameEventController;
    private GameModel gameModel;

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu fileMenu;
    @FXML
    private Menu editMenu;
    @FXML
    private Menu helpMenu;

    @FXML
    private MenuItem newMenuItem;
    @FXML
    private MenuItem openMenuItem;
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveAsMenuItem;
    @FXML
    private MenuItem quitMenuItem;
    @FXML
    private MenuItem preferencesMenuItem;
    @FXML
    private MenuItem aboutMenuItem;
    @FXML
    private MenuItem helpMenuItem;

    private MenuBarViewFxml() {}

    public static MenuBarViewFxml getInstance() {
        if (myself == null) {
            myself = new MenuBarViewFxml();

            try {
                URL fxmlUrl = MenuBarViewFxml.class.getResource("/menubar.fxml");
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

        //Part of translation
        fileMenu.setText(super.translationEventController.getTranslation("label.file"));
        editMenu.setText(super.translationEventController.getTranslation("label.edit"));
        helpMenu.setText(super.translationEventController.getTranslation("label.helpTitle"));

        newMenuItem.setText(super.translationEventController.getTranslation("label.new"));
        openMenuItem.setText(super.translationEventController.getTranslation("label.open"));
        saveMenuItem.setText(super.translationEventController.getTranslation("label.save"));
        saveAsMenuItem.setText(super.translationEventController.getTranslation("label.saveAs"));
        quitMenuItem.setText(super.translationEventController.getTranslation("label.quit"));
        preferencesMenuItem.setText(super.translationEventController.getTranslation("label.preferences"));
        aboutMenuItem.setText(super.translationEventController.getTranslation("label.aboutTitle"));
        helpMenuItem.setText(super.translationEventController.getTranslation("label.helpTitle"));

        // adding all the runnable for the update
        eventHandlers.put(GameEvent.NEW_GAME,   this::onNewGame);
        eventHandlers.put(GameEvent.LOAD_GAME,  this::onLoad);
        eventHandlers.put(GameEvent.GAME_SAVED, this::onGameSaved);
        eventHandlers.put(GameEvent.QUIT_GAME,  this::onQuit);
    }

    private void createBehaviour(HashMap<String, Command> commands) {
        // TODO: collega tutti gli altri bottoni
        // new
        this.newMenuItem.setOnAction(event -> commands.get("newGame").execute());

        // save
        this.saveMenuItem.setOnAction(event -> commands.get("saveGame").execute());

        // load
        this.openMenuItem.setOnAction(event -> commands.get("loadGame").execute());

        //quit
        this.quitMenuItem.setOnAction(event->commands.get("quitGame").execute());

        // TODO:link SaveAS with his COMMAND

        // TODO: looking out to set preferencesButton to show the preferncesView,but in an abstraction way
        // this could be a first implementation,ask to the professor
        this.preferencesMenuItem.setOnAction(event -> PreferencesViewFxml.getInstance().show());

        this.aboutMenuItem.setOnAction(event -> {
            ShowInfoDialogCommand aboutDialog = (ShowInfoDialogCommand) commands.get("dialog");
            aboutDialog.setDialog(new AboutDialog());
            aboutDialog.execute();
        });

        this.helpMenuItem.setOnAction(event -> {
            ShowInfoDialogCommand helpDialog = (ShowInfoDialogCommand) commands.get("dialog");
            helpDialog.setDialog(new HelpDialog());
            helpDialog.execute();
        });

        // add event handlers for all necessary menu items
        // ...
    }

    private void onNewGame() {
        // Save As is the only way to save: no file has been chosen yet
        saveAsMenuItem.setDisable(false);
        // Save requires an existing file path, which doesn't exist on a new game
        saveMenuItem.setDisable(true);
    }

    private void onGameSaved() {
        // A file now exists, Save can overwrite it directly from this point on
        saveMenuItem.setDisable(false);
        // Save As was already enabled by onNewGame, no need to touch it
    }

    private void onLoad() {
        // The loaded file becomes the current save path, Save can overwrite it directly
        saveMenuItem.setDisable(false);
        // Save As is available in case the user wants to save to a different file
        saveAsMenuItem.setDisable(false);
    }

    private void onQuit() {
        // No active game, neither save option makes sense
        saveMenuItem.setDisable(true);
        saveAsMenuItem.setDisable(true);
    }

    @Override
    public Node getNode() {
        return this.menuBar;
    }

    /*
    @Override
    public void update(GameEvent event) {
        // get your data from the model, if needed
        // then update this view here
        System.out.println(this.getClass().getSimpleName() + " updated on..." + System.currentTimeMillis());
    }*/

}
