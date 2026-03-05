package ch.supsi.connectfour.frontend.dispatcher;

import ch.supsi.connectfour.frontend.controller.logic.LogicController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class ColumnsSelectorDispatcher {
    @FXML
    private GridPane columnSelector;
    private BoardView boardView;
    private InfoBarView infoBarView;
    private LogicController logicController;

    public void initializeDispatcher(BoardView boardView, InfoBarView infoBarView, LogicController logicController){
        this.boardView = boardView;
        this.infoBarView = infoBarView;
        this.logicController = logicController;
    }

    public void playerMove(ActionEvent actionEvent) {
        Button button = (Button) actionEvent.getSource();
        String buttonId = button.getId();
        int buttonNumber = Integer.parseInt(buttonId.replaceAll("\\D", ""));

        boardView.insertCoin(buttonNumber);
        int playerTurn = logicController.getPLayerTurn();
        String currentPlayer = String.valueOf(playerTurn);

        if (logicController.getEmptyCells(buttonNumber) == 0){
            columnSelector.getChildren().get(buttonNumber).setVisible(false);
        }

        if (logicController.checkVictory()) {
            infoBarView.printOnScreen("Winner", currentPlayer);
            showAllButtons(false);
            return;
        } else if (logicController.checkDraw()) {
            infoBarView.printOnScreen("Draw", null);
            showAllButtons(false);
            return;
        }

        logicController.updatePlayerTurn();
        playerTurn = logicController.getPLayerTurn();
        currentPlayer = String.valueOf(playerTurn);
        infoBarView.printOnScreen("PlayerTurn", currentPlayer);
    }

    public void showAllButtons(boolean status){
        for (int i = 0; i < 7; i++) {
            columnSelector.getChildren().get(i).setVisible(status);
        }
    }
    public void showButton(int value, boolean status){
        columnSelector.getChildren().get(value).setVisible(status);
    }
}
