// InfoDialog.java
package ch.supsi.memory.frontend.view.dialog;

import ch.supsi.memory.frontend.controller.TranslationController;
import ch.supsi.memory.frontend.controller.TranslationEventController;

public abstract class InfoDialog {
    protected TranslationEventController translationController;

    public InfoDialog() {
        translationController = TranslationController.getInstance();
    }

    public abstract String getTitle();
    public abstract String getMessage();
}