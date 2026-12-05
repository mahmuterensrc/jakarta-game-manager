package sample.dao;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import sample.vao.Tournament;
import java.util.List;

@Stateless
public class TournamentDao {

    @PersistenceContext(unitName = "GamePU")
    private EntityManager em;

    public void addTournament(Tournament t) {
        em.persist(t);
    }

    public List<Tournament> getAllTournaments() {
        return em.createQuery("SELECT t FROM Tournament t", Tournament.class).getResultList();
    }

    public Tournament findById(long id) {
        return em.find(Tournament.class, id);
    }

    public void updateTournament(Tournament t) {
        em.merge(t);
    }
}