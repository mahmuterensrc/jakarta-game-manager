package sample.jms;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import java.util.logging.Logger;

@Stateless
public class TournamentRegistrationProducer {

    private static final Logger log = Logger.getLogger(TournamentRegistrationProducer.class.getName());

    @Resource(lookup = "java:/jms/queue/TournamentQueue")
    private Queue tournamentQueue;

    @Inject
    private JMSContext context;

    public void sendRegistrationRequest(long tournamentId, String tournamentName, String playerName) {
        try {
            String payload = String.format("{\"tournamentId\": %d, \"tournamentName\": \"%s\", \"playerName\": \"%s\"}",
                    tournamentId, tournamentName, playerName);

            log.info(">>> Sanding JMS Massage to Queue: " + payload);

            context.createProducer().send(tournamentQueue, payload);

            log.info(">>> Massage Successfully Delivered to Queue!");

        } catch (Exception e) {
            log.severe("JMS Massage Failed to Delivered: " + e.getMessage());
        }
    }
}