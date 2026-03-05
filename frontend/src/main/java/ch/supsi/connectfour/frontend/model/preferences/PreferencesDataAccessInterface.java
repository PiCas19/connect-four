package ch.supsi.connectfour.frontend.model.preferences;

import java.util.Properties;

public interface PreferencesDataAccessInterface {
    Properties getPreferences();
    void changeSetting(String key, String newValue);
    Properties loadLanguageByLanguageTag(String languageTag);
    String getKey(String value, String languageTag);
}
