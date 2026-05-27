package ch.supsi.memory.frontend.model;

import ch.supsi.memory.backend.application.PreferencesController;
import ch.supsi.memory.backend.dataaccess.ClusterSizeException;
import ch.supsi.memory.backend.dataaccess.InvalidLanguageException;
import ch.supsi.memory.frontend.command.ChangeLanguageCommand;

import java.io.IOException;

public class PreferencesModel extends AbstractModel implements PreferencesEventHandler {

    // singleton
    private static PreferencesModel myself;

    final private PreferencesController backend;

    //Fields
    private String languageUsed;
    private int clusterSize;

    //Constructor
    protected PreferencesModel() {
        super();
        this.backend = PreferencesController.getInstance();

        this.languageUsed = backend.getCurrentLanguage();
        this.clusterSize = backend.getClusterSize();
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
        System.out.println("CAMBIO LINGUA: " + newLan);
        try{
            this.backend.updateLanguage(newLan);
        }catch(InvalidLanguageException | IOException e){
            System.err.println(e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean changeCluster(int size) {
        // TODO: aggiorna i fields che serviranno alle view
        System.out.println("CAMBIO CLUSTER SIZE: " + size);
        try{
            this.backend.updateClusterSize(size);
        }catch(ClusterSizeException | IOException e){
            System.err.println(e.getMessage());
            return false;
        }
        return true;
    }

    //Getter
    public String getLanguageUsed() {
        return languageUsed;
    }

    public int getClusterSize() {
        return clusterSize;
    }
}