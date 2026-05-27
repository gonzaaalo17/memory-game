// AboutDialog.java
package ch.supsi.memory.frontend.view.dialog;

public class AboutDialog extends InfoDialog {
    @Override
    public String getTitle() { return super.translationController.getTranslation("label.aboutTitle"); }

    @Override
    public String getMessage() {
        return super.translationController.getTranslation("label.about");
    }
}