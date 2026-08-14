package ch.supsi.memory.backend.dataaccess;

import ch.supsi.memory.backend.application.SavedGame;

public interface SerializerInterface {
    String serialize(SavedGame savedGame);

    SavedGame deserialize(String json);
    
}
