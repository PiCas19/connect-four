package ch.supsi.connectfour.frontend;


import ch.supsi.connectfour.frontend.controller.game.GameController;
import ch.supsi.connectfour.frontend.controller.logic.LogicController;
import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import ch.supsi.connectfour.frontend.dispatcher.ColumnsSelectorDispatcher;
import ch.supsi.connectfour.frontend.dispatcher.MenuBarDispatcher;
import ch.supsi.connectfour.frontend.dispatcher.BoardView;
import ch.supsi.connectfour.frontend.dispatcher.InfoBarView;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainFx extends Application {

    public static final String APP_TITLE = "connectfour";

    private MenuBarDispatcher menuBarDispatcher;
    private ColumnsSelectorDispatcher columnsSelectorDispatcher;
    private BoardView boardView;
    private InfoBarView infoBarView;
    private final GameController gameController;
    private final PreferencesController preferencesController;
    private final LogicController logicController;

    public MainFx() throws InstantiationException {
        this.preferencesController = PreferencesController.getInstance();
        this.gameController = GameController.getInstance();
        this.logicController = LogicController.getInstance();
    }

    @Override
    public void start(Stage primaryStage) {
        // handle the main window close request
        // in real life, this event should not be dealt with here!
        // it should actually be delegated to a suitable ExitController!
        primaryStage.setOnCloseRequest(
                windowEvent -> {
                    // consume the window event (the main window would be closed otherwise no matter what)
                    windowEvent.consume();

                    // hard close the primary stage
                    // javafx guarantees the clean exit of the javafx platform, when the last application stage is closed
                    primaryStage.close();
                }
        );

        // MENU BAR
        MenuBar menuBar;
        String languageTag = preferencesController.getPreference("language-tag").toString();
        try {
            URL fxmlUrl = getClass().getResource("/graphicsElements/menubar.fxml");
            if (fxmlUrl == null) {
                return;
            }

            ResourceBundle bundle = ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));

            FXMLLoader menuBarLoader = new FXMLLoader(fxmlUrl, bundle);
            menuBar = menuBarLoader.load();
            this.menuBarDispatcher = menuBarLoader.getController();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // CONNECT-FOUR COLUMN SELECTORS
        Parent columnSelectors;
        try {
            URL fxmlUrl = getClass().getResource("/graphicsElements/columnselectors.fxml");
            if (fxmlUrl == null) {
                return;
            }

            FXMLLoader columnSelectorsLoader = new FXMLLoader(fxmlUrl);
            columnSelectors = columnSelectorsLoader.load();
            this.columnsSelectorDispatcher = columnSelectorsLoader.getController();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // CONNECT-FOUR BOARD
        Parent board;
        try {
            URL fxmlUrl = getClass().getResource("/graphicsElements/gameboard.fxml");
            if (fxmlUrl == null) {
                return;
            }

            FXMLLoader boardLoader = new FXMLLoader(fxmlUrl);
            board = boardLoader.load();
            this.boardView = boardLoader.getController();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // INFO BAR
        Parent infoBar;
        try {
            URL fxmlUrl = getClass().getResource("/graphicsElements/infobar.fxml");
            if (fxmlUrl == null) {
                // resource file not found
                return;
            }
            ResourceBundle bundle = ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));

            FXMLLoader infoBarLoader = new FXMLLoader(fxmlUrl, bundle);
            infoBar = infoBarLoader.load();
            this.infoBarView = infoBarLoader.getController();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //TestPanel

        // BORDER PANE
        BorderPane mainBorderPane = new BorderPane();


        mainBorderPane.setTop(menuBar);

        BorderPane gameBoardBorderPane = new BorderPane();
        gameBoardBorderPane.setTop(columnSelectors);
        gameBoardBorderPane.setCenter(board);
        mainBorderPane.setCenter(gameBoardBorderPane);

        mainBorderPane.setBottom(infoBar);

        // SCENE
        Scene scene = new Scene(mainBorderPane);

        // PRIMARY STAGE
        primaryStage.setTitle(MainFx.APP_TITLE);
        primaryStage.setScene(scene);
        primaryStage.show();

        preferencesController.loadLanguageByLanguageTag(languageTag);
        menuBarDispatcher.initializeDispatcher(infoBarView, primaryStage);
        columnsSelectorDispatcher.initializeDispatcher(boardView, infoBarView, logicController);
        gameController.initialize(boardView, columnsSelectorDispatcher);
        boardView.initialize(columnsSelectorDispatcher, logicController, infoBarView, gameController);
        columnsSelectorDispatcher.showAllButtons(false);
        gameController.initializePlayers();

    }

    public static void main(String[] args) {
        launch(args);
    }

}
