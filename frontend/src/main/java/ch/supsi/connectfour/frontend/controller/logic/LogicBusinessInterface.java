package ch.supsi.connectfour.frontend.controller.logic;

public interface LogicBusinessInterface {
    int getPLayerTurn();
    int getEmptyCells(int col);
    boolean checkDraw();
    boolean checkVictory();
    void updateTable(int col);
    void updatePlayerTurn();
    int getBoardCellValue(int row, int col);
    int getButtonValue(int col);
}
