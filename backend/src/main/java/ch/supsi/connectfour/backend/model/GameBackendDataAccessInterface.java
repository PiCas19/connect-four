package ch.supsi.connectfour.backend.model;

public interface GameBackendDataAccessInterface {
    boolean saveGame(Game game);
    Game loadGame(String path);
}
