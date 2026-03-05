package ch.supsi.connectfour.frontend.controller.logic;

import ch.supsi.connectfour.frontend.model.logic.LogicModel;

public class LogicController {
    private static LogicController myself;
    private final LogicBusinessInterface logicModel;

    protected LogicController(){
        this.logicModel = LogicModel.getInstance();
    }

    public static LogicController getInstance() {
        if (myself == null) {
            myself = new LogicController();
        }
        return myself;
    }

    public int getPLayerTurn() {
        return logicModel.getPLayerTurn();
    }

    public int getEmptyCells(int col) {
        return logicModel.getEmptyCells(col);
    }
    public boolean checkVictory(){
        return logicModel.checkVictory();
    }
    public boolean checkDraw(){
        return logicModel.checkDraw();
    }
    public void updateTable(int col){
        logicModel.updateTable(col);
    }
    public void updatePlayerTurn(){
        logicModel.updatePlayerTurn();
    }
    public int getBoardCellValue(int row, int col){
        return logicModel.getBoardCellValue(row, col);
    }
    public int getButtonValue(int col){
        return logicModel.getButtonValue(col);
    }
}
