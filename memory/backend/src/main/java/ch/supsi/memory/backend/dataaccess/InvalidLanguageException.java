package ch.supsi.memory.backend.dataaccess;

public class InvalidLanguageException extends RuntimeException {
    public InvalidLanguageException(String language) {
        super("Language of " + language + "not valid. Please, check User Preferences.");
    }
}
