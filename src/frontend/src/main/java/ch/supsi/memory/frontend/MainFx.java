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

public class MainFx extends Application /*implements DataView*/ {

    public static final String APP_TITLE = "memory";
//    public static final String APP_TITLESAVE = "*memory";
//
//    public Stage primaryStage;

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

    //this command is a field cause the X button of the window need to
    // quit safely
    private Command quitCommand;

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

        //gameEventController.startApplication();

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

        this.quitCommand = new QuitCommand(this.gameEventController);
        commands.put("quitGame", this.quitCommand);

        Command loadCommand = new LoadCommand(this.gameEventController);
        commands.put("loadGame", loadCommand);

        Command dialogCommand = new ShowInfoDialogCommand(this.showDialog);
        commands.put("dialog", dialogCommand);

        Command saveAsCommand = new SaveAsCommand(this.gameEventController/*, this.showDialog*/);
        commands.put("saveAsGame", saveAsCommand);

        // We start all the backend


        // SCAFFOLDING of M-V-C
        this.menuBarView.initialize(commands, this.gameModel);
        this.gameBoardView.initialize(commands, this.gameModel);
        this.toolBarView.initialize(commands, this.gameModel);
        this.userFeedbackView.initialize(this.gameModel);
        this.preferencesView.initialize(commands,preferencesModel);

        // Adding to the eventBus all the views that need to be updated every game event occurs
        List<DataView> views = List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView,this.toolBarView,this.preferencesView/*, this*/);
        for(DataView view : views)
            eventViews.subscribe(view);

        // at the end of everything we start the game
        new StartCommand(this.gameEventController).execute();
    }

    @Override
    public void start(Stage primaryStage) {
        // handle the main window close request
        // in real life, this event should not be dealt with here!
        // it should actually be delegated to a suitable ExitController!
        primaryStage.setOnCloseRequest(event -> {
            event.consume();
            this.quitCommand.execute();
        });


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

        //this.primaryStage = primaryStage;

    }

    public static void main(String[] args) {
        launch(args);
    }

//    @Override
//    public void update(GameEvent event) {
//        switch (event) {
//            case GameEvent.CARD_FLIPPED: primaryStage.setTitle(APP_TITLESAVE);
//                break;
//            case GameEvent.GAME_SAVED: primaryStage.setTitle(APP_TITLE);
//                break;
//        }
//    }
}
