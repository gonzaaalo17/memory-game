// InfoDialog.java
package ch.supsi.memory.frontend.view.dialog;

import ch.supsi.memory.frontend.controller.TranslationController;
import ch.supsi.memory.frontend.controller.TranslationEventController;

/*
 * this abstract class permits creating various dialogs messages
 * everyone with their own messages,who use the translations
 */

public abstract class InfoDialog {
    protected TranslationEventController translationController;

    public InfoDialog() {
        translationController = TranslationController.getInstance();
    }

    public abstract String getTitle();
    public abstract String getMessage();
}