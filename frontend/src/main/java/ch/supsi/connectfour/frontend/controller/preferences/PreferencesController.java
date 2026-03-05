package ch.supsi.connectfour.frontend.controller.preferences;

import ch.supsi.connectfour.frontend.model.preferences.PreferencesModel;
public class PreferencesController {

    private static PreferencesController myself;

    private final PreferencesBusinessInterface preferencesModel;

    protected PreferencesController() {
        this.preferencesModel = PreferencesModel.getInstance();
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }

        return myself;
    }

    /**
     * Return the value for the given key
     *
     * @param key
     * @return String
     */
    public Object getPreference(String key) {
        return this.preferencesModel.getPreference(key);
    }

    public void changeSetting(String key, String newKey){
        preferencesModel.changeSetting(key, newKey);
    }
    public boolean loadLanguageByLanguageTag(String languageTag) {
        return preferencesModel.loadLanguageByLanguageTag(languageTag);
    }
    public String translate(String key) {
        return preferencesModel.translate(key);
    }
    public boolean checkEquity(String val1, String val2){
        return preferencesModel.checkEquity(val1, val2);
    }
    public String getKey(String value){
        return preferencesModel.getKey(value);
    }
    public String getInitialLanguageTag(){
        return preferencesModel.getInitialLanguageTag();
    }
}
