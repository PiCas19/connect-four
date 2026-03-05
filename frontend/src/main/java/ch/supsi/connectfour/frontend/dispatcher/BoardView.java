package ch.supsi.connectfour.frontend.dispatcher;

import ch.supsi.connectfour.frontend.controller.game.GameController;
import ch.supsi.connectfour.frontend.controller.logic.LogicController;
import ch.supsi.connectfour.frontend.controller.preferences.PreferencesController;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class BoardView{


    @FXML
    GridPane table;
    private LogicController logicController;
    private final PreferencesController preferencesController = PreferencesController.getInstance();
    private ColumnsSelectorDispatcher columnsSelectorDispatcher;
    private GameController gameController;
    private InfoBarView infoBarView;
    private final static int ROWS = 6;
    private final static int COLUMNS = 7;

    public void initialize(ColumnsSelectorDispatcher columnsSelectorDispatcher, LogicController logicController, InfoBarView infoBarView, GameController gameController){
        this.columnsSelectorDispatcher = columnsSelectorDispatcher;
        this.logicController = logicController;
        this.infoBarView = infoBarView;
        this.gameController = gameController;
    }
    private Label getCell(int row, int col){
        for (Node node : table.getChildren()) {
            if (GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == col && node instanceof AnchorPane anchorPane){
                ObservableList<Node> children = anchorPane.getChildren();
                if (!children.isEmpty() && children.get(0) instanceof Label label){
                    return label;
                }
            }
        }
        return null;
    }
    private void positionIcon(Label label, int playerTurn, String iconName){
        //SET CIRCLE
        String playerColor = gameController.getPlayer(playerTurn).playerColor();
        createIcon(playerColor, iconName, label);
    }
    public void colorCell(int playerTurn, int row, int col){
        Label label = getCell(row, col);
        if (label != null && playerTurn == 0){
            label.setGraphic(null);
            label.setContentDisplay(ContentDisplay.TEXT_ONLY);
            return;
        }
        String playerIcon = gameController.getPlayer(playerTurn).playerIcon();
        String translatedIcon = preferencesController.getKey(playerIcon);

        if (playerTurn == 1){
            if (label != null){
                positionIcon(label, playerTurn, translatedIcon);
            }
        } else if (playerTurn == 2){
            if (label != null){
                positionIcon(label, playerTurn, translatedIcon);
            }
        }
    }
    private void createIcon(String playerColor, String iconName, Label label){
        Circle circle = new Circle(20, Color.web(playerColor));

        //SET IMAGE
        String iconPath = "icons/" + iconName + ".png";
        Image image = new Image(iconPath);
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(20);
        imageView.setFitWidth(20);
        //ADD IMAGE TO LABEL AND HIDE TEXT
        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(circle, imageView);
        label.setGraphic(stackPane);
        label.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
    }
    public void resetGameboard() {
        String languageTag = preferencesController.getInitialLanguageTag();
        preferencesController.loadLanguageByLanguageTag(languageTag);
        String currentPlayer = String.valueOf(logicController.getPLayerTurn());
        infoBarView.printOnScreen("PlayerTurn", currentPlayer);
        blankCells();
    }
    public void loadBoard(){
        activateButtons();
        activateCells();
        String currentPlayer = String.valueOf(logicController.getPLayerTurn());
        if(logicController.checkVictory())
            infoBarView.printOnScreen("Winner", currentPlayer);
        else
            infoBarView.printOnScreen("PlayerTurn", currentPlayer);
    }
    public void insertCoin(int col){
        //getCurrentColumnCounter
        int coinsAvailable = logicController.getEmptyCells(col);
        int playerTurn = logicController.getPLayerTurn();
        colorCell(playerTurn, coinsAvailable - 1, col);
        //Update table
        logicController.updateTable(col);
    }
    private void activateButtons(){
        for (int i = 0; i < COLUMNS; i++) {
            if (logicController.checkVictory()){
                columnsSelectorDispatcher.showAllButtons(false);
                return;
            }
            int cellValue = logicController.getButtonValue(i);
            columnsSelectorDispatcher.showButton(i, cellValue > 0);
        }
    }
    private void activateCells(){
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                int cellValue = logicController.getBoardCellValue(i, j);
                colorCell(cellValue, i, j);
            }
        }
    }
    private void blankCells(){
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                colorCell(0, i, j);
            }
        }
    }
}
