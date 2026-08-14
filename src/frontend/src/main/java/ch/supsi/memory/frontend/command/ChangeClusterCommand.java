package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.PreferencesEventController;

public class ChangeClusterCommand implements Command {

    PreferencesEventController receiver;

    private int newCluster;

    public ChangeClusterCommand(PreferencesEventController receiver){
        this.receiver = receiver;
    }

    public void setCluster(Integer newLanguage){
        this.newCluster = newLanguage;
    }

    @Override
    public void execute() {
        this.receiver.changeCluster(this.newCluster);
    }
}
