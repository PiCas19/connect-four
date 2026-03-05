package ch.supsi.connectfour.frontend.dispatcher;


import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import java.util.Locale;
import java.util.ResourceBundle;

public class InfoBarView {
    @FXML
    public Text infobarText;
    @FXML
    private Pane infobar;

    private final PreferencesController preferencesController = PreferencesController.getInstance();
    private ResourceBundle bundle;


    public void printOnScreen(String key, String additionalText) {
        String languageTag = preferencesController.getInitialLanguageTag();
        bundle = ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));

        // Retrieve translation from the resource bundle using the provided key
        String translatedText = bundle.getString(key);

        // Combine translated text with additional text
        if (additionalText != null){
            translatedText = translatedText + " " + additionalText;
        }


        infobarText = (Text) infobar.lookup("#infobarText");
        infobarText.setText(translatedText);
    }
}
