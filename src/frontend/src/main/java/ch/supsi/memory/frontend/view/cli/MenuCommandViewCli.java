package ch.supsi.memory.frontend.view.cli;

import ch.supsi.memory.frontend.command.*;
import ch.supsi.memory.frontend.controller.*;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameEventHandler;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.ControlledCliView;
import ch.supsi.memory.frontend.view.dialog.AboutDialog;
import ch.supsi.memory.frontend.view.dialog.AlertDialog;
import ch.supsi.memory.frontend.view.dialog.HelpDialog;
import ch.supsi.memory.frontend.view.dialog.PathDialog;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class MenuCommandViewCli extends AbstractDataView implements ControlledCliView {
    private static MenuCommandViewCli myself;

    private GameEventHandler gameModel;
    private GameEventController gameController;
    private PreferencesEventController preferencesEventController;

    private HashMap<String, Command> commands;

    private enum MenuState {START, IN_GAME, PREFERENCES, WIN}

    private MenuState currentState = MenuState.START;
    private MenuState previousState = MenuState.START;

    private Scanner scanner;

    private MenuCommandViewCli(){
        gameController = GameController.getInstance();
        preferencesEventController = PreferencesController.getInstance();
    }

    public static MenuCommandViewCli getInstance(){
        if (myself == null)
            myself = new MenuCommandViewCli();

        return myself;
    }

    @Override
    public void initialize(HashMap<String, Command> commands, AbstractModel model) {
        this.commands = commands;
        gameModel = (GameModel) model;

        eventHandlers.put(GameEvent.START, () -> {});
        eventHandlers.put(GameEvent.NEW_GAME, () -> {
            currentState = MenuState.IN_GAME;
        });
        eventHandlers.put(GameEvent.LOAD_GAME, () -> {
            currentState = MenuState.IN_GAME;
        });
        eventHandlers.put(GameEvent.QUIT_GAME, () -> {
            currentState = MenuState.START;
        });
        eventHandlers.put(GameEvent.CLUSTER_CHANGED, () -> {
           currentState = MenuState.PREFERENCES;
        });
        eventHandlers.put(GameEvent.LANGUAGE_CHANGED, () -> {
            currentState = MenuState.PREFERENCES;
        });
        eventHandlers.put(GameEvent.GAME_FINISHED, () -> {
            currentState = MenuState.WIN;
        });
        eventHandlers.put(GameEvent.LOAD_WINGAME, () -> {
            currentState = MenuState.WIN;
        });
    }

    @Override
    public boolean input(String input){
        if (input == null || input.isEmpty()) return true;
        input = input.trim();


        switch (currentState){
            case START -> {
                switch (input) {
                    //case "0": commands.get("startGame").execute(); return true;
                    case "n":
                        //gameController.setCurrentPath("");
                        commands.get("newGame").execute();
                        return true;
                    case "o":
                        if (gameController.hasSavedChanges()) {
                            ShowInfoDialogCommand commandLoad = (ShowInfoDialogCommand) commands.get("dialog");
                            commandLoad.setDialog(new PathDialog());
                            commandLoad.execute();

                            String path = scanner.nextLine();
                            if (path == null || path.isEmpty()) return true;
                            path = path.trim();

                            LoadCommand loadCommand = (LoadCommand) commands.get("loadGame");
                            loadCommand.setPath(Path.of(path));
                            loadCommand.execute();
                            return true;
                        }

                        ShowInfoDialogCommand commandSecure = (ShowInfoDialogCommand) commands.get("dialog");
                        commandSecure.setDialog(new AlertDialog());
                        commandSecure.execute();

                        String s = scanner.nextLine();
                        if (s == null || s.isEmpty()) return true;
                        s = s.trim();
                        if (s.equals("y")) {
                            ShowInfoDialogCommand commandLoad = (ShowInfoDialogCommand) commands.get("dialog");
                            commandLoad.setDialog(new PathDialog());
                            commandLoad.execute();

                            String path = scanner.nextLine();
                            if (path == null || path.isEmpty()) return true;
                            path = path.trim();

                            LoadCommand loadCommand = (LoadCommand) commands.get("loadGame");
                            loadCommand.setPath(Path.of(path));
                            loadCommand.execute();
                            return true;
                        } else {
                            return true;
                        }
                    case "q":
                        if (gameController.hasSavedChanges()){
                            commands.get("quit").execute();
                            return false;
                        }
                        ShowInfoDialogCommand commandQuit = (ShowInfoDialogCommand) commands.get("dialog");
                        commandQuit.setDialog(new AlertDialog());
                        commandQuit.execute();

                        String s1 = scanner.nextLine();
                        if (s1 == null || s1.isEmpty()) return true;
                        s1 = s1.trim();

                        if (s1.equals("y")) {
                            commands.get("quit").execute();
                            return false;
                        } else {
                            return true;
                        }
                    case "p": this.previousState = this.currentState; currentState = MenuState.PREFERENCES; return true;
                    case "h":
                        ShowInfoDialogCommand commandHelp = (ShowInfoDialogCommand) commands.get("dialog");
                        commandHelp.setDialog(new HelpDialog());
                        commandHelp.execute();
                        return true;
                    case "a":
                        ShowInfoDialogCommand commandAbout = (ShowInfoDialogCommand) commands.get("dialog");
                        commandAbout.setDialog(new AboutDialog());
                        commandAbout.execute();
                        return true;
                    default:
                        System.err.println(translationEventController.getTranslation("label.optionNotAvaiable"));
                        return true;
                }
            }
            case IN_GAME -> {
                String[] parts = input.trim().split("\\s+");
                if (parts.length == 2){
                    try {
                        int r = Integer.parseInt(parts[0]);
                        int c = Integer.parseInt(parts[1]);

                        FlipCommand flip = (FlipCommand) commands.get("flipCell");
                        flip.setCell(r, c);
                        flip.execute();
                    } catch (NumberFormatException e) {
                        System.err.println(translationEventController.getTranslation("label.numberFormat"));
                    }
                    return true;
                } else if (parts[0].equals("i")){
                    this.previousState = this.currentState;
                    currentState = MenuState.PREFERENCES;
                    return true;
                } else if (parts[0].equals("n")) {
                    if (gameController.hasSavedChanges()){
                        commands.get("newGame").execute();
                        return true;
                    }
                    ShowInfoDialogCommand commandQuit = (ShowInfoDialogCommand) commands.get("dialog");
                    commandQuit.setDialog(new AlertDialog());
                    commandQuit.execute();

                    String s = scanner.nextLine();
                    if (s == null || s.isEmpty()) return true;
                    s = s.trim();

                    if (s.equals("y")) {
                        commands.get("newGame").execute();
                    }
                    return true;
                } else if (parts[0].equals("o")) {
                    if (gameController.hasSavedChanges()) {
                        ShowInfoDialogCommand commandLoad = (ShowInfoDialogCommand) commands.get("dialog");
                        commandLoad.setDialog(new PathDialog());
                        commandLoad.execute();

                        String path = scanner.nextLine();
                        if (path == null || path.isEmpty()) return true;
                        path = path.trim();

                        LoadCommand loadCommand = (LoadCommand) commands.get("loadGame");
                        loadCommand.setPath(Path.of(path));
                        loadCommand.execute();
                        return true;
                    }

                    ShowInfoDialogCommand commandSecure = (ShowInfoDialogCommand) commands.get("dialog");
                    commandSecure.setDialog(new AlertDialog());
                    commandSecure.execute();

                    String s = scanner.nextLine();
                    if (s == null || s.isEmpty()) return true;
                    s = s.trim();
                    if (s.equals("y")) {
                        ShowInfoDialogCommand commandLoad = (ShowInfoDialogCommand) commands.get("dialog");
                        commandLoad.setDialog(new PathDialog());
                        commandLoad.execute();

                        String path = scanner.nextLine();
                        if (path == null || path.isEmpty()) return true;
                        path = path.trim();

                        LoadCommand loadCommand = (LoadCommand) commands.get("loadGame");
                        loadCommand.setPath(Path.of(path));
                        loadCommand.execute();
                        return true;
                    } else {
                        return true;
                    }
                } else if (parts[0].equals("q")){
                    if (gameController.hasSavedChanges()){
                        commands.get("quit").execute();
                        return false;
                    }
                    ShowInfoDialogCommand commandQuit = (ShowInfoDialogCommand) commands.get("dialog");
                    commandQuit.setDialog(new AlertDialog());
                    commandQuit.execute();

                    String s = scanner.nextLine();
                    if (s == null || s.isEmpty()) return true;
                    s = s.trim();

                    if (s.equals("y")) {
                        commands.get("quit").execute();
                        return false;
                    } else {
                        return true;
                    }
                } else if (parts[0].equals("s")){
                    commands.get("save").execute();
                    return true;
                } else if (parts[0].equals("sa")){
                    ShowInfoDialogCommand commandLoad = (ShowInfoDialogCommand) commands.get("dialog");
                    commandLoad.setDialog(new PathDialog());
                    commandLoad.execute();

                    String path = scanner.nextLine();
                    if (path == null || path.isEmpty()) return true;
                    path = path.trim();

                    SaveAsCommand saveAsCommand = (SaveAsCommand) commands.get("saveAsGame");
                    saveAsCommand.setPath(Path.of(path));
                    saveAsCommand.execute();
                    return true;
                } else {
                    System.err.println(translationEventController.getTranslation("label.optionNotAvaiable"));
                    //Reprint board

                    return true;
                }
            }
            case PREFERENCES -> {
                //input = input.toUpperCase();
                switch (input){
                    case "cl":
                        System.out.println(translationEventController.getTranslation("label.langsAvaiable") + preferencesEventController.getLanguageAvaiable().toString());
                        System.out.println(translationEventController.getTranslation("label.chooseLang"));
                        String lang = scanner.nextLine();
                        ChangeLanguageCommand commandLang = (ChangeLanguageCommand) commands.get("changeLanguage");
                        commandLang.setLanguage(lang);
                        commandLang.execute();
                        return true;
                    case "cc":
                        System.out.println(translationEventController.getTranslation("label.clustersAvaiable") + Arrays.toString(preferencesEventController.getClusterSizeAvaiable()));
                        System.out.println(translationEventController.getTranslation("label.chooseCluster"));
                        String clust = scanner.nextLine();
                        ChangeClusterCommand commandClust = (ChangeClusterCommand) commands.get("changeClust");
                        int cluster = Integer.parseInt(clust);
                        commandClust.setCluster(cluster);
                        commandClust.execute();
                        return true;
                    case "h":
                        ShowInfoDialogCommand commandHelp = (ShowInfoDialogCommand) commands.get("dialog");
                        commandHelp.setDialog(new HelpDialog());
                        commandHelp.execute();
                        return true;
                    case "a":
                        ShowInfoDialogCommand commandAbout = (ShowInfoDialogCommand) commands.get("dialog");
                        commandAbout.setDialog(new AboutDialog());
                        commandAbout.execute();
                        return true;
                    case "b":
                        this.currentState = this.previousState;
                        return true;
                    default:
                        System.err.println(translationEventController.getTranslation("label.optionNotAvaiable"));
                        return true;
                }
            }
            case WIN ->  {
                gameController.refreshBoard();
                switch (input){
                    case "q":
                        commands.get("quit").execute();
                        return false;
                    case "s": commands.get("save").execute(); return true;
                    case "sa":
                        ShowInfoDialogCommand commandLoad = (ShowInfoDialogCommand) commands.get("dialog");
                        commandLoad.setDialog(new PathDialog());
                        commandLoad.execute();

                        String path = scanner.nextLine();
                        if (path == null || path.isEmpty()) return true;
                        path = path.trim();

                        SaveAsCommand saveAsCommand = (SaveAsCommand) commands.get("saveAsGame");
                        saveAsCommand.setPath(Path.of(path));
                        saveAsCommand.execute();
                        return true;
                    default:
                        System.err.println(translationEventController.getTranslation("label.optionNotAvaiable"));
                        return true;
                }
            }
        }

        return false;
    }

    @Override
    public void show() {
        printMenu();
        System.out.print("> ");
    }

    public void start(){
        commands.get("startGame").execute();
    }

    private void printMenu(){
        switch (currentState){
            case START -> printStartMenu();
            case IN_GAME -> printInGameMenu();
            case PREFERENCES -> printPreferencesMenu();
            case WIN -> printWinMenu();
        }
    }

    private void printStartMenu(){
        System.out.println("\n--- " + translationEventController.getTranslation("label.menu")  + " ---");
        System.out.println("(n) -> "+ translationEventController.getTranslation("label.newGame"));
        System.out.println("(o) -> "+ translationEventController.getTranslation("label.loadGame"));
        System.out.println("(q) -> "+ translationEventController.getTranslation("label.quit"));
        System.out.println("(p) -> "+ translationEventController.getTranslation("label.preferences"));
        System.out.println("(h) -> "+ translationEventController.getTranslation("label.helpTitle"));
        System.out.println("(a) -> "+ translationEventController.getTranslation("label.aboutTitle"));
    }

    private void printInGameMenu(){
        System.out.println("(x y) -> "+ translationEventController.getTranslation("label.coords"));
        System.out.println("(i) -> "+ translationEventController.getTranslation("label.settings"));
        System.out.println("(n) -> "+ translationEventController.getTranslation("label.newGame"));
        System.out.println("(o) -> "+ translationEventController.getTranslation("label.loadGame"));
        System.out.println("(q) -> "+ translationEventController.getTranslation("label.quit"));
        if (gameController.isPresentPath())
            System.out.println("(s) -> "+ translationEventController.getTranslation("label.save"));
        else
            System.out.println("(sa) -> "+ translationEventController.getTranslation("label.saveAs"));


    }

    private void printPreferencesMenu(){
        System.out.println("\n--- " + translationEventController.getTranslation("label.preferences") + " ---");
        System.out.println("(cl) -> " + translationEventController.getTranslation("label.changeLanguage"));
        System.out.println("(cc) -> " + translationEventController.getTranslation("label.changeClusterSize"));
        System.out.println("(h) -> " + translationEventController.getTranslation("label.helpTitle"));
        System.out.println("(a) -> " + translationEventController.getTranslation("label.aboutTitle"));
        System.out.println("(b) -> " + translationEventController.getTranslation("label.back"));
    }

    private void printWinMenu(){
        if (gameController.isPresentPath())
            System.out.println("(s) -> "+ translationEventController.getTranslation("label.save"));
        else
            System.out.println("(sa) -> "+ translationEventController.getTranslation("label.saveAs"));
        System.out.println("(q) -> "+ translationEventController.getTranslation("label.quit"));
    }

    //Non necessario chiama automaticamente quello sopra
    @Override
    public void update(GameEvent event) {
        super.update(event);
    }

    @Override
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }
}
