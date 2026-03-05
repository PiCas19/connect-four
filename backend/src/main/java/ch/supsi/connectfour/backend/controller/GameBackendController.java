package ch.supsi.connectfour.backend.controller;

import ch.supsi.connectfour.backend.model.GameBackendModel;

public class GameBackendController {
    private static GameBackendController myself;
    private final GameBackendBusinessInterface gameBackendModel;

    protected GameBackendController(){
        this.gameBackendModel = GameBackendModel.getInstance();
    }

    public static GameBackendController getInstance() {
        if (myself == null) {
            myself = new GameBackendController();
        }

        return myself;
    }

    public int getPlayerTurn() {
        return gameBackendModel.getPlayerTurn();
    }

    public int getEmptyCells(int col) {
        return gameBackendModel.getEmptyCells(col);
    }
    public boolean checkDraw(){
        return gameBackendModel.checkDraw();
    }

    public boolean checkVictory(){
        return gameBackendModel.checkVictory();
    }
    public void updateTable(int col){
        gameBackendModel.updateTable(col);
    }
    public void updatePlayerTurn(){
        gameBackendModel.updatePlayerTurn();
    }
    public boolean saveGame() {
        return gameBackendModel.saveGame();
    }

    public boolean saveGameAs(String path) {
        return gameBackendModel.saveGameAs(path);
    }

    public boolean loadGame(String path) {
        return gameBackendModel.loadGame(path);
    }

    public boolean newGame() {
        return gameBackendModel.newGame();
    }
    public int getBoardCellValue(int row, int col){
        return gameBackendModel.getBoardCellValue(row, col);
    }
    public int getButtonValue(int col){
        return gameBackendModel.getButtonValue(col);
    }
}
