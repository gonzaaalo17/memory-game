package ch.supsi.memory.frontend;

import ch.supsi.memory.frontend.command.*;
import ch.supsi.memory.frontend.controller.*;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.model.PreferencesModel;
import ch.supsi.memory.frontend.view.*;
import ch.supsi.memory.frontend.view.dialog.InfoDialogView;
import ch.supsi.memory.frontend.view.fx.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;

public class MainFx extends Application {

    public static final String APP_TITLE = "memory";

    private final AbstractModel gameModel;
    private final AbstractModel preferencesModel;
    private final ControlledFxView menuBarView;
    private final ControlledFxView toolBarView;
    private final ControlledFxView gameBoardView;
    private final ControlledFxView preferencesView;
    private final UncontrolledFxView userFeedbackView;
    private final GameEventController gameEventController;
    private final PlayerEventController playerEventController;
    private final PreferencesEventController preferencesEventController;
    private final EventBus eventViews;
    // dialog abstraction
    private  final InfoDialogView showDialog;

    public MainFx() {
        // GAME MODEL
        this.gameModel = GameModel.getInstance();
        this.preferencesModel = PreferencesModel.getInstance();

        // VIEWS
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.toolBarView = ToolBarViewFxml.getInstance();
        this.gameBoardView = GameBoardViewFxml.getInstance();
        this.userFeedbackView = UserFeedbackViewFxml.getInstance();
        this.preferencesView = PreferencesViewFxml.getInstance();

        // CONTROLLERS
        this.gameEventController = GameController.getInstance();
        this.playerEventController = GameController.getInstance();
        this.preferencesEventController = PreferencesController.getInstance();

        // Eventbus who will collect all views that need being updated
        this.eventViews = EventBus.getInstance();

        // DIALOGS
        this.showDialog = InfoDialogViewFxml.getInstance();

        gameEventController.startApplication();

        // COMMANDS
        HashMap<String, Command> commands = new HashMap<>();

        Command saveCommand = new SaveCommand(this.gameEventController);
        commands.put("saveGame", saveCommand);

        Command flipCommand = new FlipCommand(this.playerEventController);
        commands.put("flipCell", flipCommand);

        Command changeLanguageCommand = new ChangeLanguageCommand(this.preferencesEventController);
        commands.put("changeLanguage", changeLanguageCommand);

        Command changeClusterSize = new ChangeClusterCommand(this.preferencesEventController);
        commands.put("changeClusterSize",changeClusterSize);

        Command newGameCommand = new NewGameCommand(this.gameEventController);
        commands.put("newGame", newGameCommand);

        Command quitCommand = new QuitCommand(this.gameEventController);
        commands.put("quitGame", quitCommand);

        Command loadCommand = new LoadCommand(this.gameEventController);
        commands.put("loadGame", loadCommand);

        Command dialogCommand = new ShowInfoDialogCommand(this.showDialog);
        commands.put("dialog", dialogCommand);

        // SCAFFOLDING of M-V-C
        this.menuBarView.initialize(commands, this.gameModel);
        this.gameBoardView.initialize(commands, this.gameModel);
        this.toolBarView.initialize(commands, this.gameModel);
        this.userFeedbackView.initialize(this.gameModel);
        this.preferencesView.initialize(commands,preferencesModel);

        // Adding to the eventBus all the views that need to be updated every game event occurs
        List<DataView> views = List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView,this.toolBarView);
        for(DataView view : views)
            eventViews.subscribe(view);

    }

    @Override
    public void start(Stage primaryStage) {
        // handle the main window close request
        // in real life, this event should not be dealt with here!
        // it should actually be delegated to a suitable ExitController!
        primaryStage.setOnCloseRequest(
                windowEvent -> {
                    // consume the window event (the main window would be closed otherwise no matter what)
                    windowEvent.consume();

                    // quit the app
                    // remove this hard close
                    // delegate the work to a suitable controller
                    primaryStage.close();
                }
        );

        // SCAFFOLDING OF MAIN PANE
        BorderPane mainBorderPane = new BorderPane();
        VBox topVBox = new VBox();
        topVBox.getChildren().add(this.menuBarView.getNode());
        topVBox.getChildren().add(this.toolBarView.getNode());
        mainBorderPane.setTop(topVBox);
        mainBorderPane.setCenter(this.gameBoardView.getNode());
        mainBorderPane.setBottom(this.userFeedbackView.getNode());

        // SCENE
        Scene scene = new Scene(mainBorderPane);

        // PRIMARY STAGE
        primaryStage.setTitle(MainFx.APP_TITLE);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.toFront();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
