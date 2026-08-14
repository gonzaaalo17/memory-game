package ch.supsi.memory.frontend.view.dialog;

public class AlertDialog extends InfoDialog {
    @Override
    public String getTitle() {
        //return "titolo alert";
        return translationController.getTranslation("label.alertTitle");
    }
    @Override
    public String getMessage() {
        //return "messaggio alert";
        return translationController.getTranslation("label.messageAlert");
    }
}