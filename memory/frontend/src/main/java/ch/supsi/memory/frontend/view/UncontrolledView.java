package ch.supsi.memory.frontend.view;

import ch.supsi.memory.frontend.model.AbstractModel;

/**
 * Interface for views that only need a model, without any commands.
 * Used for passive views that just display information.
 */

public interface UncontrolledView extends DataView {

    void initialize(AbstractModel model);

}
