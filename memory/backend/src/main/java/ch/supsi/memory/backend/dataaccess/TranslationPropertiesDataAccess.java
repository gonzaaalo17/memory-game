package ch.supsi.memory.backend.dataaccess;

import ch.supsi.memory.backend.business.TranslationDataAccessInterface;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class TranslationPropertiesDataAccess implements TranslationDataAccessInterface {
    private static final String languagesFile = "/languageTranslatable.properties";

    private static TranslationPropertiesDataAccess myself;
    private List<String> languageAvaiable;

    private TranslationPropertiesDataAccess(){
        this.languageAvaiable = getSupportedLanguages();
    }

    public static TranslationPropertiesDataAccess getInstance(){
        if (myself == null) {
            myself = new TranslationPropertiesDataAccess();
        }
        return myself;
    }


    //TODO
    //Change because the properties file is not visible when we build the app
    //From the i18n Folder retrive the name of the translations file and use it as list of Language Avaiable
    @Override
    public List<String> getSupportedLanguages(){
        if (languageAvaiable != null)
            return languageAvaiable;
        List<String> languageAvaiableCache;

//        try {
//
//
//        } catch (Exception e) {
//            /**
//            * This is a really exceptional error and not recoverable, as it is outr own system
//            * That cannor access resourceboundle properly. Therefore, user should be notified, but cannot
//            * do anything, so after notifying, app should be closed.
//            *
//            * NOTE FORNTEND HAS TO CAPTURE THIS EXCEPTION!!!
//            * Maybe show a message like showPopup("Application failed to load. The app will close.");
//            * Then close app
//            */
//
//            throw new RuntimeException("Failed to load supported languages", e);
//        }

        Properties properties = new Properties();

       try (InputStream is = getClass().getResourceAsStream(languagesFile)) {
           properties.load(is);


           String[] langs = properties.getProperty("languages").split(",");

           this.languageAvaiable = Arrays.asList(langs);
           languageAvaiableCache = Arrays.asList(langs);

           return languageAvaiableCache;
       } catch (IOException e){

           //Usually impossible because the file is our file so it cannot be unreadable

           throw new RuntimeException("Failed to load supported languages", e);
       }
    }

    @Override
    public String getTranslationOf(String key, String lang) {
        if (lang == null) {
            return key;
        }

        Locale locale = Locale.forLanguageTag(lang);

        ResourceBundle bundle = ResourceBundle.getBundle("i18n.translations", locale);
        return bundle.getString(key);
    }
}
