package ch.supsi.memory.frontend.view.dialog;

public class PathDialog extends InfoDialog{
    @Override
    public String getTitle() {
        return translationController.getTranslation("label.pathTitle");
    }

    @Override
    public String getMessage() {
        return translationController.getTranslation("label.path");
    }
}
