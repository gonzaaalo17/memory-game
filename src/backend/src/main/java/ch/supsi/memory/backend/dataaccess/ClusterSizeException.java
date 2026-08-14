package ch.supsi.memory.backend.dataaccess;

public class ClusterSizeException extends Exception {

    public ClusterSizeException(int amount) {
        super("label.clustNot");
    }
}
