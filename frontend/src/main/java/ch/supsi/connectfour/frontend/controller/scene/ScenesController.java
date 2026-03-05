package ch.supsi.connectfour.frontend.controller.scene;

import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import ch.supsi.connectfour.frontend.model.scene.SceneModel;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.concurrent.atomic.AtomicBoolean;

public class ScenesController {
    private static ScenesController myself;
    private final SceneBusinessInterface sceneModel;
    private final PreferencesController preferencesController = PreferencesController.getInstance();
    protected ScenesController(){
        this.sceneModel = SceneModel.getInstance();
    }
    public static ScenesController getInstance() {
        if (myself == null) {
            myself = new ScenesController();
        }

        return myself;
    }

    public void displayMenu(String menuName){
        String languageTag = preferencesController.getInitialLanguageTag();
        this.sceneModel.displayScene(menuName, languageTag);
    }

    public boolean showConfirmationAlert(String title, String header, String content){
        String languageTag = preferencesController.getInitialLanguageTag();
        preferencesController.loadLanguageByLanguageTag(languageTag);
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);

        // Customize the button types
        ButtonType buttonTypeYes = new ButtonType(preferencesController.translate("Yes"));
        ButtonType buttonTypeNo = new ButtonType(preferencesController.translate("No"));

        // Set the button types for the alert
        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);

        AtomicBoolean answer = new AtomicBoolean(false);

        // Show the alert and wait for user response
        alert.showAndWait().ifPresent(response -> {
            if (response == buttonTypeYes) {
                answer.set(true);
            }
        });
        return answer.get();
    }

}
