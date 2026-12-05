package sample.dao;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import sample.vao.Game;


import java.util.List;

@Stateless
public class GameDao implements GameDaoInterface {

    @PersistenceContext(unitName = "GamePU")
    private EntityManager em ;

    @Override
    public List<Game> getGames(){return em.createNamedQuery("Game.getGames",Game.class).getResultList();}
    @Override
    public void addGame(Game g){em.persist(g);}
    @Override
    public void editGame(Game g,Game gameOnUi){em.merge(gameOnUi);}
    @Override
    public void deleteGame(Game g){
        Game managedGame = em.find(Game.class,g.getGameId());
        if(managedGame != null){
            em.remove(managedGame);
        }
    }

    @Override
    public Game findById(long id){
       return em.createNamedQuery("Game.findById",Game.class)
               .setParameter("id",id)
               .getSingleResult();
    }

    @Override
    public List<Game> filterGamesByYear(int start, int end){
        return em.createNamedQuery("Game.filterByYear",Game.class)
                .setParameter("start",start)
                .setParameter("end",end)
                .getResultList();
    }
}
