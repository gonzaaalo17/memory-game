// HelpDialog.java
package ch.supsi.memory.frontend.view.dialog;

public class HelpDialog extends InfoDialog {
    @Override
    public String getTitle() { return super.translationController.getTranslation("label.helpTitle"); }

    @Override
    public String getMessage() {
        return super.translationController.getTranslation("label.help");
    }
}