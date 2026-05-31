package ch.supsi.memory.frontend.view;

import ch.supsi.memory.frontend.command.Command;
import ch.supsi.memory.frontend.model.AbstractModel;

import java.util.HashMap;

/**
 * Interface for views that need commands and a model to work.
 * The initialize() method is used to pass these dependencies when the app starts.
 */


public interface ControlledView extends DataView {

    void initialize(HashMap<String, Command> commands, AbstractModel model);

}
