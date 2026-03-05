package ch.supsi.connectfour.frontend.dispatcher;

import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class HelpDispatcher implements Initializable {
    private final PreferencesController preferencesController = PreferencesController.getInstance();
    @FXML
    private Label titleLabel;
    @FXML
    private Label objectiveLabel;
    @FXML
    private Label howToPlayLabel;
    @FXML
    private Label gridDescriptionLabel;
    @FXML
    private Label turnsDescriptionLabel;
    @FXML
    private Label winDescriptionLabel;
    @FXML
    private Label additionalFeaturesLabel;
    @FXML
    private Label feedbackFeatureLabel;
    @FXML
    private Label saveLoadFeatureLabel;
    @FXML
    private Label customizationFeatureLabel;
    @FXML
    private Label languageSupportFeatureLabel;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String languageTag = preferencesController.getInitialLanguageTag();
        preferencesController.loadLanguageByLanguageTag(languageTag);
        titleLabel.setText(preferencesController.translate("Connect4"));
        objectiveLabel.setText(preferencesController.translate("Objective"));
        howToPlayLabel.setText(preferencesController.translate("HowToPlay"));
        gridDescriptionLabel.setText(preferencesController.translate("RulesOne"));
        turnsDescriptionLabel.setText(preferencesController.translate("RulesTwo"));
        winDescriptionLabel.setText(preferencesController.translate("RulesThree"));
        additionalFeaturesLabel.setText(preferencesController.translate("AdditionalFeatures"));
        feedbackFeatureLabel.setText(preferencesController.translate("FeaturesOne"));
        saveLoadFeatureLabel.setText(preferencesController.translate("FeaturesTwo"));
        customizationFeatureLabel.setText(preferencesController.translate("FeaturesThree"));
        languageSupportFeatureLabel.setText(preferencesController.translate("FeaturesFour"));
    }
}
