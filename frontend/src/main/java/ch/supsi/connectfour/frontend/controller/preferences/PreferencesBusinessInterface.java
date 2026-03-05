package ch.supsi.connectfour.frontend.controller.preferences;

public interface PreferencesBusinessInterface {

    Object getPreference(String key);
    void changeSetting(String key, String newValue);
    boolean checkEquity(String val1, String val2);
    boolean loadLanguageByLanguageTag(String languageTag);
    String translate(String key);
    String getKey(String value);
    String getInitialLanguageTag();

}
