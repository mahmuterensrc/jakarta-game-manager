package sample.jsf;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import sample.dao.GameDaoInterface;
import sample.dao.TournamentDao;
import sample.vao.Game;
import sample.vao.Tournament;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Logger;
import java.time.Year;

@Named("games")
@SessionScoped
public class GameJsfBean implements Serializable {

    @Getter
    @Setter
    private Game gameOnUi = new Game();

    @Getter
    @Setter
    private Tournament newTournament = new Tournament();

    //A Placeholder for a game that we want to hold on, recognize its information. Mostly used for the communication of data table and dialogs
    @Getter
    @Setter
    private Game gameOnTable;

    //A Placeholder for the id that we would like to search
    @Getter
    @Setter
    private long searchId=0;

    @Getter
    @Setter
    private int[] yearRangeFilter = {0,Year.now().getValue()};

    //A method for updating the gameOnUi to perform edits without having to write all the things from scratch. Shallow copy performed
    public void updateGameOnUi(Game g){
        gameOnTable = g;
        gameOnUi.setTitle(g.getTitle());
        gameOnUi.setPublisher(g.getPublisher());
        gameOnUi.setReleaseYear(g.getReleaseYear());
        gameOnUi.setGenre(g.getGenre());
        gameOnUi.setPlatform(g.getPlatform());
        gameOnUi.setGameId(g.getGameId());
        gameOnUi.setDetails(g.getDetails());
    }

    Logger log=Logger.getLogger(this.getClass().getName());

    @EJB
    private GameDaoInterface gameDao;
    
    @EJB
    private TournamentDao tournamentDao;

    public List<Game> getAllGames(){
        List<Game> ret=gameDao.getGames();
        log.info("All Games: "+ret.getFirst().getTitle() + " "+  ret.get(1).getTitle()+ " ...");
        return ret;
    }

    public List<Game> getFilteredGames(){
        List<Game> ret = gameDao.filterGamesByYear(yearRangeFilter[0],yearRangeFilter[1]);
        log.info("Games By Filter: "+ret.getFirst().getTitle() + " "+  ret.get(1).getTitle()+ " ...");
        return ret;
    }

    //Standard add method
    public void addGameFromUi(){
        log.info("Adding: "+gameOnUi.getTitle());
        gameDao.addGame(gameOnUi);
        gameOnUi= new Game();
    }
    //Standard delete method
    public void deleteGameFromUi(Game g){
        log.info("Deleting: " +g.getTitle());
        gameDao.deleteGame(g);
    }
    //Standard edit method
    public void editGameFromUi() {
        log.info("Editing: "+gameOnTable.getTitle());
        gameDao.editGame(gameOnTable,gameOnUi);
        clearGameOnUi();
    }

    //Clearing the gameOnUi for the "Add Game" button to have clear input boxes
    public void clearGameOnUi(){
        gameOnUi.setTitle("");
        gameOnUi.setPublisher("");
        gameOnUi.setReleaseYear(0);
        gameOnUi.setGenre("");
        gameOnUi.setPlatform("");
        gameOnUi.setGameId(0);
        gameOnUi.setDetails("");
    }

    //A method for finding the game by id and give the massage of success or failure
    public void findGameById(){
        Game fg = gameDao.findById(searchId);

        if (fg != null) {
            gameOnTable = fg;
            org.primefaces.PrimeFaces.current().ajax().addCallbackParam("isFound", true);
        } else {
            org.primefaces.PrimeFaces.current().ajax().addCallbackParam("isFound", false);
        }
    }

    public void prepareTournament(Game g){
        this.gameOnTable = g;
        this.newTournament = new Tournament();
    }

    public void createTournamentFromUi(){
        log.info("Creating "+newTournament.getTournamentName());
        newTournament.setGame(gameOnTable);
        tournamentDao.addTournament(newTournament);
        newTournament = new Tournament();

    }
}
