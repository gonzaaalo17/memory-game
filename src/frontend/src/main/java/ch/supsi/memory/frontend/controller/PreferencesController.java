package ch.supsi.memory.frontend.controller;

import ch.supsi.memory.frontend.model.GameModel;
import ch.supsi.memory.frontend.model.PreferencesModel;
import ch.supsi.memory.frontend.view.DataView;

import java.util.List;

/*
 * this class manage all the game events in the preferences context deciding
 * what to do in case the failed or not,and they communicate it to the eventBus
 */

public class PreferencesController extends AbstractController implements PreferencesEventController {

    private static PreferencesController myself;

    final private PreferencesModel preferencesModel;

    //private List<DataView> views;

    // Constructor
    private PreferencesController() {
        this.preferencesModel = PreferencesModel.getInstance();
    }

    // Singleton
    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }

        return myself;
    }

    // PreferencesEventController Methods
    @Override
    public void changeLanguage(String newLan) {
        // TODO: write all the logics to change the language

        this.preferencesModel.changeLanguage(newLan);
        this.publish(GameEvent.LANGUAGE_CHANGED);
    }

    @Override
    public void changeCluster(int size) {
        // TODO: write all the logics to change the cluster size

        this.preferencesModel.changeCluster(size);
        this.publish(GameEvent.CLUSTER_CHANGED);
    }

    //Getter
    @Override
    public String getLanguage(){
        return preferencesModel.getLanguageUsed();
    }

    @Override
    public int getCluster(){
        return preferencesModel.getClusterSize();
    }

    @Override
    public List<String> getLanguageAvaiable(){
        return preferencesModel.getAllowedLanguages();
    }

    @Override
    public int[] getClusterSizeAvaiable(){
        return preferencesModel.getAllowedClusterSizes();
    }

}