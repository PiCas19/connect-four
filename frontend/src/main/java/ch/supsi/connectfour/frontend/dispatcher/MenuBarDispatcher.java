package ch.supsi.connectfour.frontend.dispatcher;

import ch.supsi.connectfour.frontend.controller.game.GameController;
import ch.supsi.connectfour.frontend.controller.scene.ScenesController;
import javafx.event.ActionEvent;
import javafx.scene.control.MenuItem;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class MenuBarDispatcher {
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveasMenuItem;
    private final GameController gameController = GameController.getInstance();
    private final ScenesController scenesController = ScenesController.getInstance();
    private InfoBarView infoBarView;
    private Stage stage;

    public void initializeDispatcher(InfoBarView infoBarView, Stage stage){
        this.infoBarView = infoBarView;
        this.stage = stage;
    }

    public void newGame(ActionEvent actionEvent) {
        // decode this event
        // delegate it to a suitable controller
        if (gameController.startNewGame()){
            saveMenuItem.setVisible(false);
            saveasMenuItem.setVisible(true);
        }
    }

    public void openGame(ActionEvent actionEvent) {
        // decode this event
        // delegate it to a suitable controller
        if (this.gameController.openGame()) {
            saveMenuItem.setVisible(true);
            saveasMenuItem.setVisible(true);
        }

    }

    public void saveGame(ActionEvent actionEvent) {
        // decode this event
        // delegate it to a suitable controller
        if (this.gameController.saveGame())
            infoBarView.printOnScreen("GameSaved", "");
    }

    public void saveGameAs(ActionEvent actionEvent) {
        // decode this event
        // delegate it to a suitable controller
        if (this.gameController.saveGameAs()){
            infoBarView.printOnScreen("GameSaved", "");
            saveMenuItem.setVisible(true);
        }
    }

    public void quit(ActionEvent actionEvent) {
        // decode this event
        // delegate it to a suitable controller
        this.gameController.quitGame(stage);
    }

    public void showAbout(ActionEvent actionEvent) {
        scenesController.displayMenu("about.fxml");
    }

    public void showHelp(ActionEvent actionEvent) {
        scenesController.displayMenu("help.fxml");
    }

    public void editPreferences(ActionEvent actionEvent) {
        scenesController.displayMenu("preferencesmenu.fxml");
    }

}
