package ch.supsi.memory.backend.dataaccess;

public class ClusterSizeException extends Exception {

    public ClusterSizeException(int amount) {
        super("Cluster size of " + amount + "not valid, as Board cannot be properly generated. Please, check User Preferences.");
    }
}
