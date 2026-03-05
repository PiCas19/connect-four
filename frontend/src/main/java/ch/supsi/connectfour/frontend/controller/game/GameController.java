package ch.supsi.connectfour.frontend.controller.game;

import ch.supsi.connectfour.frontend.dispatcher.ColumnsSelectorDispatcher;
import ch.supsi.connectfour.frontend.model.game.GameModel;
import ch.supsi.connectfour.frontend.dispatcher.BoardView;
import ch.supsi.connectfour.frontend.model.game.Player;
import javafx.stage.Stage;

public class GameController {
    private static GameController myself;
    private final GameModelInterface gameModel;
    private BoardView boardView;
    private ColumnsSelectorDispatcher columnsSelectorDispatcher;

    protected GameController() {
        this.gameModel = GameModel.getInstance();
    }

    public static GameController getInstance() {
        if(myself == null) {
            myself = new GameController();
        }

        return myself;
    }

    public void initialize(BoardView boardView, ColumnsSelectorDispatcher columnsSelectorDispatcher) {
        this.boardView = boardView;
        this.columnsSelectorDispatcher = columnsSelectorDispatcher;
    }

    public boolean startNewGame() {
        return gameModel.newGame(boardView, columnsSelectorDispatcher);
    }
    public void initializePlayers(){
        gameModel.initializePlayers();
    }
    public boolean openGame() {
        return gameModel.loadGame(boardView);
    }

    public boolean saveGame() {
        return this.gameModel.saveGame();
    }

    public boolean saveGameAs() {
        return this.gameModel.saveGameAs();
    }

    public void quitGame(Stage stage) {
        this.gameModel.quitGame(stage);
    }
    public Player getPlayer(int turn){
        return gameModel.getPlayer(turn);
    }
}
