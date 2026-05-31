package ch.supsi.memory.frontend;

import ch.supsi.memory.frontend.command.*;
import ch.supsi.memory.frontend.controller.*;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.model.utility.ScannerWrapper;
import ch.supsi.memory.frontend.view.ControlledCliView;
import ch.supsi.memory.frontend.view.ControlledView;
import ch.supsi.memory.frontend.view.DataView;
import ch.supsi.memory.frontend.view.UncontrolledCliView;
import ch.supsi.memory.frontend.view.cli.*;
import ch.supsi.memory.frontend.view.dialog.InfoDialogView;

import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class MainClassCli {
    private static MainClassCli myself;

    //Model
    private final AbstractModel gameModel;

    //Controller
    private final GameEventController gameEventController;
    private final PlayerEventController playerEventController;
    private final PreferencesEventController preferencesEventController;
    private final EventBus eventViews;

    //View
    UncontrolledCliView welcomeView;
    UncontrolledCliView preferencesView;
    ControlledView gameBoardView;
    MenuCommandViewCli commandsView; //need the real instance for the start
    InfoDialogView infoDialogView;
    UncontrolledCliView winView;

    protected MainClassCli() {
        //Models
        gameModel = GameModel.getInstance();

        //View
        welcomeView = WelcomeViewCli.getInstance();
        preferencesView = PreferencesViewCli.getInstance();
        gameBoardView = GameBoardViewCli.getInstance();
        commandsView = MenuCommandViewCli.getInstance();
        infoDialogView = InfoDialogCli.getInstance();
        winView = WinViewCli.getInstance();

        //Controllers
        gameEventController = GameController.getInstance();
        preferencesEventController = PreferencesController.getInstance();
        playerEventController = GameController.getInstance();
        eventViews = EventBus.getInstance();

        //Commands set
        HashMap<String, Command> commands = new HashMap<>();

        Command startCommand = new StartCommand(this.gameEventController);
        commands.put("startGame", startCommand);

        Command newGameCommand = new NewGameCommand(this.gameEventController);
        commands.put("newGame", newGameCommand);

        Command loadGame = new LoadCommand(this.gameEventController);
        commands.put("loadGame", loadGame);

        Command saveGame = new SaveCommand(this.gameEventController);
        commands.put("save", saveGame);

        Command saveAsGame = new SaveAsCommand(this.gameEventController);
        commands.put("saveAsGame", saveAsGame);

        Command quitCommand = new QuitCommand(this.gameEventController);
        commands.put("quit", quitCommand);

        //Command preferences
        Command changeLanguageCommand = new ChangeLanguageCommand(this.preferencesEventController);
        commands.put("changeLanguage", changeLanguageCommand);

        Command changeClusterCommand = new ChangeClusterCommand(this.preferencesEventController);
        commands.put("changeClust", changeClusterCommand);

        Command about = new ShowInfoDialogCommand(this.infoDialogView);
        commands.put("dialog", about);

        //Player event command
        Command flipCommand = new FlipCommand(this.playerEventController);
        commands.put("flipCell", flipCommand);

        // SCAFFOLDING of M-V-C
        gameBoardView.initialize(commands, this.gameModel);
        commandsView.initialize(commands, this.gameModel);
        preferencesView.initialize(this.gameModel);
        welcomeView.initialize(this.gameModel);
        winView.initialize(this.gameModel);

        //Pass to EventBus every view (because for each interaction it will update the view)
        List<DataView> views = List.of(this.welcomeView, this.gameBoardView, this.preferencesView, this.commandsView, this.winView);
        for (DataView view : views){
            eventViews.subscribe(view);
        }

    }

    public static MainClassCli getInstance(){
        if (myself == null)
            myself = new MainClassCli();

        return myself;
    }

    public void process(){
        boolean game = true;
        //commandsView.input("0");
        commandsView.start();
        try (ScannerWrapper sc = new ScannerWrapper()) {
            //Add scanner for each ControlledCliView
            Scanner scanner = sc.getScanner();

            commandsView.setScanner(scanner);

            while (game) {
                commandsView.show();
                String input = scanner.nextLine();
                game = commandsView.input(input);
            }
        } catch (Exception e) {
            System.err.println("Error...");
        }
    }

}
