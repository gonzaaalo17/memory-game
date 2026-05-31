package ch.supsi.memory.frontend.view.fx;

import ch.supsi.memory.frontend.controller.GameEvent;
import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.view.AbstractDataView;
import ch.supsi.memory.frontend.view.UncontrolledFxView;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.text.Text;

import java.io.IOException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * View responsible for displaying feedback messages to the user at the bottom of the window.
 * It consists of a scrollable Text element inside a ScrollPane.
 *
 * Unlike other views, it does not register specific handlers per event type.
 * Instead, it overrides update() directly: on every GameEvent, it sets the
 * Text content to the translated message associated with that event,
 * retrieved via GameEvent.getMessage() which delegates to TranslationController.
 *
 * This view implements UncontrolledFxView because it requires no Command objects
 * and only needs the GameModel reference for potential future use.
 */

public class UserFeedbackViewFxml extends AbstractDataView implements UncontrolledFxView {

    private static UserFeedbackViewFxml myself;

    private GameModel gameModel;

    @FXML
    private ScrollPane containerPane;

    @FXML
    private Text userFeedbackBar;

    private UserFeedbackViewFxml() {}

    public static UserFeedbackViewFxml getInstance() {
        if (myself == null) {
            myself = new UserFeedbackViewFxml();

            try {
                URL fxmlUrl = UserFeedbackViewFxml.class.getResource("/userfeedbackbar.fxml");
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
    public void initialize(AbstractModel model) {
        this.gameModel = (GameModel) model;
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update(GameEvent event) {
        userFeedbackBar.setText(event.getMessage());
        super.update(event);
    }
}
