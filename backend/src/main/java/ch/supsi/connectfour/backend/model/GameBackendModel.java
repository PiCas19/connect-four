package ch.supsi.connectfour.backend.model;

import ch.supsi.connectfour.backend.controller.GameBackendBusinessInterface;
import ch.supsi.connectfour.backend.view.GameBackendDataAccess;

public class GameBackendModel implements GameBackendBusinessInterface{
    private static GameBackendModel myself;
    private final GameBackendDataAccessInterface gameDao;
    private Game game;

    protected GameBackendModel() {
        this.gameDao = GameBackendDataAccess.getInstance();
    }

    public static GameBackendModel getInstance() {
        if (myself == null) {
            myself = new GameBackendModel();
        }

        return myself;
    }

    @Override
    public int getPlayerTurn() {
        return game.getCurrentPlayer();
    }

    @Override
    public int getEmptyCells(int col) {
        return getButtonValue(col);
    }

    @Override
    public boolean checkVictory() {
        int[][] logicTable = game.getLogicTable();
        final int HEIGHT = logicTable.length;
        final int WIDTH = logicTable[0].length;
        final int EMPTY_SLOT = 0;
        for (int r = 1; r < HEIGHT; r++) {
            for (int c = 0; c < WIDTH; c++) {
                int player = logicTable[r][c];
                if (player == EMPTY_SLOT)
                    continue;

                if (checkHorizontal(logicTable, r, c, player, WIDTH) ||
                        checkVertical(logicTable, r, c, player, HEIGHT) ||
                        checkDiagonal(logicTable, r, c, player, HEIGHT, WIDTH)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkHorizontal(int[][] table, int r, int c, int player, int width) {
        return c + 3 < width &&
                player == table[r][c + 1] &&
                player == table[r][c + 2] &&
                player == table[r][c + 3];
    }

    private boolean checkVertical(int[][] table, int r, int c, int player, int height) {
        return r + 3 < height &&
                player == table[r + 1][c] &&
                player == table[r + 2][c] &&
                player == table[r + 3][c];
    }

    private boolean checkDiagonal(int[][] table, int r, int c, int player, int height, int width) {
        return (r + 3 < height && c + 3 < width &&
                player == table[r + 1][c + 1] &&
                player == table[r + 2][c + 2] &&
                player == table[r + 3][c + 3]) ||
                (r + 3 < height && c - 3 >= 0 &&
                player == table[r + 1][c - 1] &&
                player == table[r + 2][c - 2] &&
                player == table[r + 3][c - 3]);
    }

    @Override
    public boolean checkDraw(){
        for (int i = 0; i < Game.COLUMNS; i++) {
            if (getEmptyCells(i) > 0)
                return false;
        }
        return true;
    }

    @Override
    public void updateTable(int col) {
        int coinsAvailable = getButtonValue(col);
        game.getLogicTable()[coinsAvailable][col] = game.getCurrentPlayer();
        game.getLogicTable()[0][col] = --coinsAvailable;
    }

    @Override
    public void updatePlayerTurn() {
        if (game.getCurrentPlayer() == 1)
            game.setCurrentPlayer(2);
        else
            game.setCurrentPlayer(1);
    }

    @Override
    public boolean saveGame() {
        return gameDao.saveGame(game);
    }

    @Override
    public boolean saveGameAs(String path) {
        game.setFilePath(path.toLowerCase().endsWith(".json") ? path : path + ".json");
        return gameDao.saveGame(game);
    }

    @Override
    public boolean loadGame(String path) {
        this.game = gameDao.loadGame(path);
        if (game != null){
            game.setFilePath(path);
            return true;
        }
        return false;
    }

    @Override
    public boolean newGame() {
        game = new Game();
        return true;
    }

    @Override
    public int getBoardCellValue(int row, int col) {
        return game.getLogicTable()[row + 1][col];
    }

    @Override
    public int getButtonValue(int col) {
        return game.getLogicTable()[0][col];
    }
}
