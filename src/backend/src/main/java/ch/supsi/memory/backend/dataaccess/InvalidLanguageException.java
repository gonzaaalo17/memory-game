package ch.supsi.memory.backend.dataaccess;

public class InvalidLanguageException extends RuntimeException {
    public InvalidLanguageException(String language) {
        super("label.langNot");
    }
}
