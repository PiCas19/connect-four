package ch.supsi.connectfour.frontend.dispatcher;

import ch.supsi.connectfour.frontend.controller.about.AboutController;
import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.fxml.Initializable;
import javafx.scene.text.Font;

import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class AboutDispatcher implements Initializable {
    @FXML
    private Label titleLabel;
    @FXML
    private Label versionLabel;
    @FXML
    private Label buildDateLabel;
    @FXML
    private VBox developersBox;
    private final PreferencesController preferencesController = PreferencesController.getInstance();
    private final AboutController aboutController = AboutController.getInstance();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String languageTag = preferencesController.getInitialLanguageTag();
        Locale locale = Locale.forLanguageTag(languageTag);
        preferencesController.loadLanguageByLanguageTag(languageTag);
        String titleApp = preferencesController.translate("Connect4");
        String version = preferencesController.translate("Version");
        String buildDateText = preferencesController.translate("BuildDate");
        String developedBy = preferencesController.translate("DevelopedBy");
        String numberVersion = aboutController .showNumberVersion();
        String buildDate = aboutController .showBuildDate();
        List<String> developers = aboutController .showDevelopers();

        titleLabel.setText(titleApp);
        versionLabel.setText(version + " " + numberVersion);
        buildDateLabel.setText(buildDateText + " " + formatDateString(buildDate, locale));
        if (developers != null) {
            StringBuilder developersText = new StringBuilder(developedBy + ": ");
            for (int i = 0; i < developers.size(); i++) {
                developersText.append(developers.get(i));
                if (i < developers.size() - 1) {
                    developersText.append(", ");
                }
            }
            Label developersLabel = new Label(developersText.toString());
            developersLabel.setFont(new Font(15));
            developersBox.getChildren().add(developersLabel);
        }
    }

    private String formatDateString(String dateString, Locale locale) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd"); // Adjust this according to the actual format
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMMM yyyy", locale);
        Date date;
        try {
            date = inputFormat.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
            return dateString; // Return the original string if parsing fails
        }
        return outputFormat.format(date);
    }
}
