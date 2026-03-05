package ch.supsi.connectfour.frontend.model.preferences;

import ch.supsi.connectfour.frontend.controller.preferences.PreferencesBusinessInterface;
import ch.supsi.connectfour.frontend.view.preferences.PreferencesPropertiesDataAccess;

import java.util.Properties;

public class PreferencesModel implements PreferencesBusinessInterface {

    private static PreferencesModel myself;

    private final PreferencesDataAccessInterface preferencesDao;

    private final Properties userPreferences;
    private String currentLanguageTag;
    private String initialLanguageTag;
    private Properties translations;

    protected PreferencesModel() {
        this.preferencesDao = PreferencesPropertiesDataAccess.getInstance();
        this.userPreferences = preferencesDao.getPreferences();
    }

    public static PreferencesModel getInstance() {
        if (myself == null) {
            myself = new PreferencesModel();
        }

        return myself;
    }

    @Override
    public Object getPreference(String key) {
        if (key == null || key.isEmpty()) {
            return null;
        }

        if (userPreferences == null) {
            return null;
        }

        return userPreferences.get(key);
    }
    @Override
    public String getInitialLanguageTag(){
        return initialLanguageTag;
    }

    @Override
    public void changeSetting(String key, String newValue) {
        preferencesDao.changeSetting(key, newValue);
    }

    @Override
    public boolean checkEquity(String val1, String val2){
        if (val1 == null || val2 == null)
            return false;
        if (val1.isEmpty() || val2.isEmpty())
            return false;
        return val1.equals(val2);
    }

    @Override
    public boolean loadLanguageByLanguageTag(String languageTag) {
        this.translations = preferencesDao.loadLanguageByLanguageTag(languageTag);
        if (this.translations == null) {
            // return failure
            return false;
        }

        // set the current language tag
        this.currentLanguageTag = languageTag;
        if (initialLanguageTag == null)
            initialLanguageTag = currentLanguageTag;
        // return all good
        return true;
    }

    @Override
    public String translate(String key) {
        if (this.translations == null) {
            return null;
        }

        return (String) translations.get(key);
    }

    @Override
    public String getKey(String value) {
        if (value == null || value.isEmpty())
            return null;
        return preferencesDao.getKey(value, currentLanguageTag);
    }

}
