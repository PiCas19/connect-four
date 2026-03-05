package ch.supsi.connectfour.frontend.view.scene;

import ch.supsi.connectfour.frontend.model.scene.ScenePreferencesDataAccessInterface;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class ScenePropertiesDataAccess implements ScenePreferencesDataAccessInterface {
    private static ScenePropertiesDataAccess dao;
    private static final String defaultScenesPath = "/graphicsElements/";
    protected ScenePropertiesDataAccess() {}

    // singleton instantiation of this data access object
    // guarantees only a single instance exists in the life of the application
    public static ScenePropertiesDataAccess getInstance() {
        if (dao == null) {
            dao = new ScenePropertiesDataAccess();
        }

        return dao;
    }
    @Override
    public void displayScene(String menuName, String languageTag) {
        Stage stage = new Stage();
        stage.setOnCloseRequest(
                windowEvent -> {
                    // consume the window event (the main window would be closed otherwise no matter what)
                    windowEvent.consume();

                    // hard close the primary stage
                    // javafx guarantees the clean exit of the javafx platform, when the last application stage is closed
                    stage.close();
                }
        );
        Parent root;
        try {
            URL fxmlUrl = getClass().getResource(defaultScenesPath + menuName);
            if (fxmlUrl == null) {
                return;
            }
            ResourceBundle bundle = ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));
            FXMLLoader rootLoader = new FXMLLoader(fxmlUrl, bundle);
            root = rootLoader.load();
        } catch (IOException e){
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
        BorderPane pane = new BorderPane();
        pane.setCenter(root);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
