package ch.supsi.connectfour.frontend.controller.game;

import ch.supsi.connectfour.frontend.dispatcher.BoardView;
import ch.supsi.connectfour.frontend.dispatcher.ColumnsSelectorDispatcher;
import ch.supsi.connectfour.frontend.model.game.Player;
import javafx.stage.Stage;

public interface GameModelInterface {
    boolean newGame(BoardView boardView, ColumnsSelectorDispatcher columnsSelectorDispatcher);

    boolean loadGame(BoardView boardView);

    boolean saveGame();

    boolean saveGameAs();

    void quitGame(Stage stage);

    void initializePlayers();

    Player getPlayer(int turn);
}
