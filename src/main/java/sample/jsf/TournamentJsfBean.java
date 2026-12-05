package sample.jsf;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import sample.dao.TournamentDao;
import sample.jms.TournamentRegistrationProducer;
import sample.vao.Tournament;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Logger;

@Named("tournamentsBean")
@SessionScoped
public class TournamentJsfBean implements Serializable {

    @EJB
    private TournamentDao tournamentDao;

    @EJB
    private TournamentRegistrationProducer jmsProducer;

    Logger log=Logger.getLogger(this.getClass().getName());

    public List<Tournament> getAllTournaments() {
        return tournamentDao.getAllTournaments();
    }

    @Getter @Setter
    private Tournament selectedTournament;

    @Getter @Setter
    private String playerName = "";

    public void prepareRegistration(Tournament t) {
        this.selectedTournament = t;
        this.playerName = "";
    }

    public void joinTournament() {
        log.info("Sending Tournament Registration for "+playerName);
        jmsProducer.sendRegistrationRequest(
                selectedTournament.getTournamentId(),
                selectedTournament.getTournamentName(),
                playerName
        );

        this.playerName = "";
    }
}