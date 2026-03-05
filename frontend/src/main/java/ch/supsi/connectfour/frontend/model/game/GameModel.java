package ch.supsi.connectfour.frontend.model.game;

import ch.supsi.connectfour.backend.controller.GameBackendController;
import ch.supsi.connectfour.frontend.controller.game.GameModelInterface;
import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import ch.supsi.connectfour.frontend.controller.scene.ScenesController;
import ch.supsi.connectfour.frontend.dispatcher.BoardView;
import ch.supsi.connectfour.frontend.dispatcher.ColumnsSelectorDispatcher;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GameModel implements GameModelInterface{
    private static GameModel myself;
    private final GameBackendController gameBackendController;
    private final PreferencesController preferencesController = PreferencesController.getInstance();
    private final ScenesController scenesController = ScenesController.getInstance();
    private boolean firstGame = true;
    private final static int NUM_OF_PLAYERS = 2;
    private final List<Player> players = new ArrayList<>();

    protected GameModel() {
        this.gameBackendController = GameBackendController.getInstance();
    }

    public static GameModel getInstance() {
        if(myself == null) {
            myself = new GameModel();
        }

        return myself;
    }

    @Override
    public boolean newGame(BoardView boardView, ColumnsSelectorDispatcher columnsSelectorDispatcher) {
        if (firstGame){
            if (gameBackendController.newGame()) {
                boardView.resetGameboard();
                columnsSelectorDispatcher.showAllButtons(true);
                firstGame = false;
                return true;
            }
        } else if (scenesController.showConfirmationAlert(preferencesController.translate("ConfirmationDialog"),
                preferencesController.translate("NewGameHeader"),
                preferencesController.translate("ContentOne")) && gameBackendController.newGame()){
            boardView.resetGameboard();
            columnsSelectorDispatcher.showAllButtons(true);
            return true;
        }
        return false;
    }

    public boolean loadGame(BoardView boardView) {
        if (firstGame || scenesController.showConfirmationAlert(preferencesController.translate("ConfirmationDialog"),
                preferencesController.translate("LoadGameHeader"),
                preferencesController.translate("ContentOne"))){
            firstGame = false;
            Stage primaryStage = new Stage();
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Open Game File");

            fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));

            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("JSON Files", "*.json")
            );

            File selectedFile = fileChooser.showOpenDialog(primaryStage);

            if (selectedFile != null && gameBackendController.loadGame(selectedFile.getAbsolutePath())) {
                gameBackendController.loadGame(selectedFile.getAbsolutePath());
                boardView.loadBoard();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean saveGame() {
        return gameBackendController.saveGame();
    }

    @Override
    public boolean saveGameAs() {
        Stage stage = new Stage();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Game As...");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("JSON Files", "*.json")
        );
        fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
        File file = fileChooser.showSaveDialog(stage);
        return file != null && gameBackendController.saveGameAs(file.getAbsolutePath());
    }

    @Override
    public void quitGame(Stage stage) {
        if(scenesController.showConfirmationAlert(preferencesController.translate("ConfirmationDialog"),
                preferencesController.translate("QuitHeader"),
                preferencesController.translate("ContentOne"))) {
            stage.close();
        }
    }

    @Override
    public void initializePlayers() {
        for (int i = 1; i < NUM_OF_PLAYERS + 1; i++) {
            String tag = "color-player" + i;
            String color = preferencesController.getPreference(tag).toString();
            tag = "icon-player" + i;
            String icon = preferencesController.getPreference(tag).toString();
            players.add(new Player(icon, color));
        }
    }

    @Override
    public Player getPlayer(int turn) {
        return players.get(turn - 1);
    }


}
