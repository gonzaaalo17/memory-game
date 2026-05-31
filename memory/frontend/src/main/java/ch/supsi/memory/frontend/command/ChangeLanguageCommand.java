package ch.supsi.memory.frontend.command;

import ch.supsi.memory.frontend.controller.PreferencesEventController;

/*
* this class will set the language of the game
* the selected language need to be setted before execute it
*/

public class ChangeLanguageCommand implements Command {

    PreferencesEventController receiver;

    private String newLanguage;

    public ChangeLanguageCommand(PreferencesEventController receiver){
        this.receiver = receiver;
    }

    public void setLanguage(String newLanguage){
        this.newLanguage = newLanguage;
    }

    @Override
    public void execute() {
        this.receiver.changeLanguage(this.newLanguage);
    }
}
