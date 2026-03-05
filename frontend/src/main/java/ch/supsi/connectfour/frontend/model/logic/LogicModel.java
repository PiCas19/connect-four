package ch.supsi.connectfour.frontend.model.logic;

import ch.supsi.connectfour.backend.controller.GameBackendController;
import ch.supsi.connectfour.frontend.controller.logic.LogicBusinessInterface;

public class LogicModel implements LogicBusinessInterface {
    private static LogicModel myself;
    private final GameBackendController gameBackendController;

    protected LogicModel() {
        this.gameBackendController = GameBackendController.getInstance();
    }

    public static LogicModel getInstance() {
        if (myself == null) {
            myself = new LogicModel();
        }

        return myself;
    }

    @Override
    public int getPLayerTurn() {
        return gameBackendController.getPlayerTurn();
    }

    @Override
    public int getEmptyCells(int col) {
        return gameBackendController.getEmptyCells(col);
    }

    @Override
    public boolean checkDraw() {
        return gameBackendController.checkDraw();
    }

    @Override
    public boolean checkVictory() {
        return gameBackendController.checkVictory();
    }

    @Override
    public void updateTable(int col) {
        gameBackendController.updateTable(col);
    }

    @Override
    public void updatePlayerTurn() {
        gameBackendController.updatePlayerTurn();
    }

    @Override
    public int getBoardCellValue(int row, int col) {
        return gameBackendController.getBoardCellValue(row, col);
    }

    @Override
    public int getButtonValue(int col) {
        return gameBackendController.getButtonValue(col);
    }
}
