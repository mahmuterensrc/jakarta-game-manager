package sample.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.TextMessage;
import java.util.logging.Logger;
import sample.dao.TournamentDao;
import sample.vao.Tournament;

@MessageDriven(name = "TournamentRegistrationMDB", activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "java:/jms/queue/TournamentQueue"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
        @ActivationConfigProperty(propertyName = "acknowledgeMode", propertyValue = "Auto-acknowledge")
})
public class TournamentRegistrationMDB implements MessageListener {

    private static final Logger log = Logger.getLogger(TournamentRegistrationMDB.class.getName());

    @EJB
    private TournamentDao tournamentDao;

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof TextMessage) {
                String payload = ((TextMessage) message).getText();
                log.info("[MDB Worker] New Massage Received: " + payload);

                String tIdStr = payload.split("\"tournamentId\": ")[1].split(",")[0].trim();
                long tournamentId = Long.parseLong(tIdStr);

                String pNameStr = payload.split("\"playerName\": \"")[1].split("\"")[0];

                Tournament t = tournamentDao.findById(tournamentId);

                if (t == null) {
                    log.severe("NOTIFICATION [Failure]: Tournament not found in DB!");
                    return;
                }

                if (t.isFull()) {
                    log.warning("NOTIFICATION [Failure]: Registration denied. Tournament '" + t.getTournamentName() + "' is full!");
                    return;
                }

                if (t.getRegisteredPlayers().contains(pNameStr)) {
                    log.warning("NOTIFICATION [Failure]: Player '" + pNameStr + "' is already registered to this tournament!");
                    return;
                }

                t.getRegisteredPlayers().add(pNameStr);
                tournamentDao.updateTournament(t);

                log.info("NOTIFICATION [Success]: Player '" + pNameStr + "' successfully registered to '" + t.getTournamentName() + "'.");

            }
        } catch (Exception e) {
            log.severe("Error processing JMS message: " + e.getMessage());
        }
    }
}