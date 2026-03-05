package ch.supsi.connectfour.frontend.dispatcher;

import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;


public class PreferencesDispatcher implements Initializable {
    private final PreferencesController preferencesController = PreferencesController.getInstance();
    @FXML
    private ComboBox<String> languageCombox;
    @FXML
    private ComboBox<String> iconComboxPlayer1;
    @FXML
    private ComboBox<String> iconComboxPlayer2;
    @FXML
    private ColorPicker colorSetter1;
    @FXML
    private ColorPicker colorSetter2;
    @FXML
    private Label savedText;
    private String color1, color2, icon1, icon2, language;
    private boolean isFirstExecution = true;


    public void initialize(URL url, ResourceBundle resourceBundle) {
        String player1Icon = preferencesController.getPreference("icon-player1").toString();
        String player2Icon = preferencesController.getPreference("icon-player2").toString();
        String languageTag = preferencesController.getInitialLanguageTag();
        String player1Color = preferencesController.getPreference("color-player1").toString();
        String player2Color = preferencesController.getPreference("color-player2").toString();
        preferencesController.loadLanguageByLanguageTag(languageTag);

        languageCombox.setItems(FXCollections.observableArrayList(
                preferencesController.translate("it-CH"),
                preferencesController.translate("en-US")
        ));
        iconComboxPlayer1.setItems(FXCollections.observableArrayList(
                preferencesController.translate("Star"),
                preferencesController.translate("Moon"),
                preferencesController.translate("Sword"),
                preferencesController.translate("Shield")
        ));
        iconComboxPlayer2.setItems(iconComboxPlayer1.getItems());

        languageCombox.setValue(preferencesController.translate(languageTag));
        iconComboxPlayer1.setValue(preferencesController.translate(preferencesController.getKey(player1Icon)));
        iconComboxPlayer2.setValue(preferencesController.translate(preferencesController.getKey(player2Icon)));

        colorSetter1.setValue(Color.web(player1Color));
        colorSetter2.setValue(Color.web(player2Color));
    }

    private boolean isSettingsChanged() {

        return !(color1.equals(colorSetter1.getValue().toString()) &&
                color2.equals(colorSetter2.getValue().toString()) &&
                icon1.equals(iconComboxPlayer1.getValue()) &&
                icon2.equals(iconComboxPlayer2.getValue()) &&
                language.equals(languageCombox.getValue()));
    }

    public void save(ActionEvent event){
        if(isFirstExecution || isSettingsChanged()) {
            color1 = colorSetter1.getValue().toString();
            color2 = colorSetter2.getValue().toString();
            icon1 = iconComboxPlayer1.getValue();
            icon2 = iconComboxPlayer2.getValue();
            language = languageCombox.getValue();
            isFirstExecution = false;
        }
        else {
            return;
        }

        if (preferencesController.checkEquity(color1, color2) && preferencesController.checkEquity(icon1, icon2)){
            savedText.setTextFill(Color.RED);
            savedText.setVisible(true);
            savedText.setText(preferencesController.translate("AllFieldsEquals"));
            return;
        }
        savedText.setTextFill(Color.GREEN);
        savedText.setVisible(true);
        savedText.setText(preferencesController.translate("Saved"));

        if (language != null && !language.isEmpty()) {
            String language1 = preferencesController.translate("it-CH");
            String language2 = preferencesController.translate("en-US");

            if (language.equals(language1)) {
                preferencesController.changeSetting("language-tag", "it-CH");
                preferencesController.loadLanguageByLanguageTag(language1);
            } else if (language.equals(language2)) {
                preferencesController.changeSetting("language-tag", "en-US");
                preferencesController.loadLanguageByLanguageTag(language2);
            }
        }

        if (color1 != null)
            preferencesController.changeSetting("color-player1", colorSetter1.getValue().toString());

        if (color2 != null)
            preferencesController.changeSetting("color-player2", colorSetter2.getValue().toString());

        if (icon1 != null)
            preferencesController.changeSetting("icon-player1", iconComboxPlayer1.getValue());

        if (icon2 != null)
            preferencesController.changeSetting("icon-player2", iconComboxPlayer2.getValue());
    }

}
