package sample.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GameRestClient {

    private static final String BASE_URL = "http://localhost:8080/my-jsf-sample-project/api/games";
    private static final HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) {
        System.out.println("--- STARTING REST API CLI CLIENT ---");

        try {
            System.out.println("\n[1] GET REQUEST: Getting All Games ...");
            HttpRequest getRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();
            HttpResponse<String> getResponse = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("Answer Code: " + getResponse.statusCode());
            System.out.println("Received JSON: " + getResponse.body());

            System.out.println("\n[2] POST REQUEST: Adding New Game...");
            String newGameJson = """
                    {
                        "title": "Cyberpunk 2077",
                        "publisher": "CD Projekt",
                        "releaseYear": 2020,
                        "genre": "RPG",
                        "platform": "PC",
                        "details": "Welcome to Night City via REST API!"
                    }
                    """;
            HttpRequest postRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(newGameJson))
                    .build();
            HttpResponse<String> postResponse = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("Answer Code: " + postResponse.statusCode());
            System.out.println("Received JSON (Added): " + postResponse.body());

            System.out.println("\n[3] PUT REQUEST: Updating The Game of ID 1...");
            String updateGameJson = """
                    {
                        "title": "Half-Life 2 (Updated via API)",
                        "publisher": "Valve",
                        "releaseYear": 2004,
                        "genre": "FPS",
                        "platform": "PC",
                        "details": "Updated details from CLI!"
                    }
                    """;
            HttpRequest putRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/1"))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(updateGameJson))
                    .build();
            HttpResponse<String> putResponse = client.send(putRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("Answer Code: " + putResponse.statusCode());

        } catch (Exception e) {
            System.err.println("API Communication Error: " + e.getMessage());
        }
    }
}