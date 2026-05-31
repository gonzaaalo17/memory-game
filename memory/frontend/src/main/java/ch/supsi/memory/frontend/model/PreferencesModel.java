package ch.supsi.memory.frontend.model;

import ch.supsi.memory.backend.application.PreferencesController;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;
import ch.supsi.memory.frontend.command.ChangeLanguageCommand;
import ch.supsi.memory.frontend.controller.TranslationController;
import ch.supsi.memory.frontend.controller.TranslationEventController;

import java.io.IOException;
import java.util.List;

/*
 * this class is the window to face the backend,who actually controls
 * if the User actions are permitted by the backend throught boolean values
 */

public class PreferencesModel extends AbstractModel implements PreferencesEventHandler {

    // singleton
    private static PreferencesModel myself;

    final private PreferencesController backend;

    //TODO da cambiare il model non puo stampare a schermo con i sout ma dovrebbero farlo solo le view
    private final TranslationEventController translationEventController;

    //Constructor
    protected PreferencesModel() {
        super();
        this.backend = PreferencesController.getInstance();
        translationEventController = TranslationController.getInstance();
    }

    //Singleton
    public static PreferencesModel getInstance() {
        if (myself == null) {
            myself = new PreferencesModel();
        }

        return myself;
    }

    @Override
    public boolean changeLanguage(String newLan) {
        // TODO: aggiorna i fields che serviranno alle view
        //System.out.println("CAMBIO LINGUA: " + newLan);
        try{
            this.backend.updateLanguage(newLan);
        }catch(InvalidLanguageException | IOException e){
            System.err.println(translationEventController.getTranslation(e.getMessage()));
            return false;
        }

        return true;
    }

    @Override
    public boolean changeCluster(int size) {
        // TODO: aggiorna i fields che serviranno alle view
        //System.out.println("CAMBIO CLUSTER SIZE: " + size);
        try{
            this.backend.updateClusterSize(size);
        }catch(ClusterSizeException | IOException e){
            System.err.println(translationEventController.getTranslation(e.getMessage()));
            return false;
        }
        return true;
    }

    @Override
    public int[] getAllowedClusterSizes(){
        return this.backend.getAllowedClusterSizes();
    }

    @Override
    public List<String> getAllowedLanguages(){
        return this.backend.getAllowedLanguages();
    }

    //Getter
    public String getLanguageUsed() {
        return this.backend.getCurrentLanguage();
    }

    public int getClusterSize() {
        return this.backend.getClusterSize();
    }
}