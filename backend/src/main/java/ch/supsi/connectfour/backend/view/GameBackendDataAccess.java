package ch.supsi.connectfour.backend.view;

import ch.supsi.connectfour.backend.model.Game;
import ch.supsi.connectfour.backend.model.GameBackendDataAccessInterface;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GameBackendDataAccess implements GameBackendDataAccessInterface {
    public static GameBackendDataAccess dao;
    private final JSONObject jsonObject = new JSONObject();

    protected GameBackendDataAccess() {}

    public static GameBackendDataAccess getInstance() {
        if (dao == null) {
            dao = new GameBackendDataAccess();
        }

        return dao;
    }

    @Override
    public boolean saveGame(Game game) {
        jsonObject.put("playerturn", game.getCurrentPlayer());
        JSONArray matrix = new JSONArray();
        for (int[] row : game.getLogicTable()) {
            JSONArray jsonArray = new JSONArray();
            for (int val: row) {
                jsonArray.put(val);
            }
            matrix.put(jsonArray);
        }
        jsonObject.put("matrix", matrix);
        try (FileWriter fileWriter = new FileWriter(game.getFilePath())) {
            fileWriter.write(jsonObject.toString());
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public Game loadGame(String path) {
        try {
            Game game = new Game();
            String content = new String(Files.readAllBytes(Paths.get(path)));
            JSONObject jsonObject = new JSONObject(content);
            game.setCurrentPlayer(jsonObject.getInt("playerturn"));
            JSONArray matrix = jsonObject.getJSONArray("matrix");

            for (int i = 0; i < matrix.length(); i++) {
                JSONArray row = matrix.getJSONArray(i);
                for (int j = 0; j < row.length(); j++) {
                    game.insertIntoTable(i, j, row.getInt(j));
                }
            }
            return game;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
