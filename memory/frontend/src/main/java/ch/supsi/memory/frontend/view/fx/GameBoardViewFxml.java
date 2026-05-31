package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.command.Command;
import ch.supsi.memory.frontend.command.FlipCommand;
import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.controller.PlayerEventController;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.ControlledFxView;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/*
 * View responsible for rendering and managing the top menu bar of the application.
 * It is structured into three menus: File (new, open, save, saveAs, quit),
 * Edit (preferences), and Help (about, help).
 *
 * It reacts to game events to enable or disable save-related menu items:
 * - On NEW_GAME: only saveAs is enabled (no file path exists yet).
 * - On GAME_SAVED: save is enabled (a file path now exists).
 * - On LOAD_GAME: both save and saveAs are enabled.
 * - On QUIT_GAME: both are disabled and the JavaFX platform exits.
 *
 * All user interactions are delegated to Command objects received at initialization.
 * Labels are set via TranslationController to support multiple languages.
 */


public class GameBoardViewFxml extends AbstractDataView implements ControlledFxView {

    private static GameBoardViewFxml myself;

    private PlayerEventController playerEventController;

    private GameModel gameModel;

    // we create an array of buttons just to avoid rewriting so much buttons on repeat
    // formore it would be useful when we have to modify some cells only using two coordinates
    private Button[][] gridCells;

    @FXML
    private GridPane containerPane;

    private GameBoardViewFxml() {}

    public static GameBoardViewFxml getInstance() {
        if (myself == null) {
            myself = new GameBoardViewFxml();

            // path to declare this class as the controller of gameborad.fxml
            try {
                URL fxmlUrl = GameBoardViewFxml.class.getResource("/gameboard.fxml");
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
        // we initialize all the button array
        this.gridCells = new Button[8][6];

        this.createBehaviour(commands);

        // useful in case we need to fetch extra info from our game model
        this.gameModel = (GameModel) model;

        this.setGridDisabled(true);

        eventHandlers.put(GameEvent.START,      this::onStart);
        eventHandlers.put(GameEvent.NEW_GAME,     () -> { setGridDisabled(false); refreshBoard(); });
        eventHandlers.put(GameEvent.LOAD_GAME,    () -> { setGridDisabled(false); refreshBoard(); });
        eventHandlers.put(GameEvent.QUIT_GAME,    () -> setGridDisabled(true));
        eventHandlers.put(GameEvent.GAME_FINISHED, () -> setGridDisabled(true));
        eventHandlers.put(GameEvent.CARD_FLIPPED, this::refreshBoard);
    }

    private void createBehaviour(HashMap<String, Command> commands) {
        FlipCommand command = (FlipCommand) commands.get("flipCell");

        // we setAction for all the buttons,formore we add every button to the bidimensional array
        for (Node node : containerPane.getChildren()) {
            if (node instanceof Button cell) {
                Integer rowIndex = GridPane.getRowIndex(cell);
                Integer colIndex = GridPane.getColumnIndex(cell);

                final int r = (rowIndex == null) ? 0 : rowIndex;
                final int c = (colIndex == null) ? 0 : colIndex;

                // add the button
                gridCells[r][c] = cell;

                cell.setOnAction(event -> {
                    command.setCell(r, c);
                    command.execute();
                });
            }
        }
    }

    @Override
    public void onStart() {
        setGridDisabled(true);
        //refreshBoard();
    }

    private void setGridDisabled(boolean disabled) {
        for (Button[] row : gridCells) {
            for (Button btn : row) {
                if (btn != null) btn.setDisable(disabled);
            }
        }
    }

    private void refreshBoard() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 6; c++) {
                if (gridCells[r][c] != null) {
                    gridCells[r][c].setText(String.valueOf(gameModel.getCardValue(r, c)));
                }
            }
        }
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }


    /*
    @Override
    public void update(GameEvent event) {
        // TODO: again this method asks to the GameModel the state of the GameBoard

        // get your data from the model, if needed
        // then update this view here
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        Date date = new Date(System.currentTimeMillis());
        System.out.println(this.getClass().getSimpleName() + " updated on..." + dateFormat.format(date));
    }*/

}
