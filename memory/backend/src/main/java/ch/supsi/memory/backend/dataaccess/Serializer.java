package ch.supsi.memory.backend.dataaccess;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import ch.supsi.memory.backend.application.SavedGame;

public class Serializer implements SerializerInterface {
    /**
     * This class is in charge of JUST serialize a SavedGame object 
     * to a human-readable file (json has been chosen) and deserialize
     * a json file to savedObject file. This is intended to keep correct 
     * encapsulation and separation of responsabilities in FileManager.
     * 
     * Called in FileManager through an interface.
     * USed dependancy to serialize to json: GSON
     * https://github.com/google/gson/blob/main/UserGuide.md
     */

    @Override
    public String serialize(SavedGame savedGame) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(savedGame);
    }

    @Override
    public SavedGame deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, SavedGame.class);       
    }
}
