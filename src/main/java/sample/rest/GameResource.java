package sample.rest;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import sample.dao.GameDaoInterface;
import sample.vao.Game;

import java.util.List;

@Path("/games")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class GameResource {

    @EJB
    private GameDaoInterface gameDao;

    @GET
    public Response getAllGames() {
        List<Game> games = gameDao.getGames();
        return Response.ok(games).build();
    }

    @GET
    @Path("/{id}")
    public Response getGameById(@PathParam("id") int id) {
        try {
            Game game = gameDao.findById(id);
            return Response.ok(game).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Game not found!\"}").build();
        }
    }

    @POST
    public Response addGame(Game game) {
        gameDao.addGame(game);
        return Response.status(Response.Status.CREATED).entity(game).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateGame(@PathParam("id") int id, Game updatedGame) {
        try {
            Game existingGame = gameDao.findById(id);
            updatedGame.setGameId(id);

            gameDao.editGame(existingGame, updatedGame);

            return Response.ok(updatedGame).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Cannot update. Game not found!\"}").build();
        }
    }
}