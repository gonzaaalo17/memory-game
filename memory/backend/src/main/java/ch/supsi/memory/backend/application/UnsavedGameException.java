package ch.supsi.memory.backend.application;

public class UnsavedGameException extends RuntimeException {
    public UnsavedGameException() {
        super("There are unsaved changes");
    }
}
