package ch.supsi.connectfour.backend.controller;

public interface GameBackendBusinessInterface {
    int getPlayerTurn();
    int getEmptyCells(int col);
    boolean checkVictory();
    boolean checkDraw();
    void updateTable(int col);
    void updatePlayerTurn();
    boolean saveGame();
    boolean saveGameAs(String path);
    boolean loadGame(String path);
    boolean newGame();
    int getBoardCellValue(int row, int col);
    int getButtonValue(int col);
}
