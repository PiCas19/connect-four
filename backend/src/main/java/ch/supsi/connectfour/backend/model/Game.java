package ch.supsi.connectfour.backend.model;

import java.util.Arrays;
import java.util.Random;

public class Game {
    private String filePath;
    public static final int ROWS = 7;
    public static final int COLUMNS = 7;

    private final int[][] logicTable = new int[ROWS][COLUMNS];
    private int currentPlayer;

    public Game() {
        Arrays.fill(logicTable[0], 6);

        for (int i = 1; i < logicTable[0].length; i++) {
            Arrays.fill(logicTable[i], 0);
        }
        Random random = new Random();
        currentPlayer = random.nextInt(1, 3);
    }

    public String getFilePath() {
        return filePath;
    }

    public int[][] getLogicTable() {
        return logicTable;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(int currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    public void insertIntoTable(int row, int col, int val){
        this.logicTable[row][col] = val;
    }
}
