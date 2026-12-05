package sample.dao;

import jakarta.ejb.Remote;
import sample.vao.Game;

import java.util.List;

@Remote
public interface GameDaoInterface {
    void addGame(Game g);
    List<Game> getGames();
    List<Game> filterGamesByYear(int a ,int b);
    void deleteGame(Game g);
    void editGame(Game gameOnTable,Game gameOnUi);
    Game findById(long year);
}
