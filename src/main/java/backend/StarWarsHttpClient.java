package backend;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class StarWarsHttpClient {
    private HttpClient client;
    private String baseURI;


    public StarWarsHttpClient(String baseURL) {
        this.client = HttpClient.newHttpClient();
        this.baseURI = Helpers.normalizeBaseURL(baseURL);
    }

    public String get(String url) throws IOException, InterruptedException {
        String tempURL = this.baseURI + url;
        URI uri = URI.create(tempURL);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();

        HttpResponse<String> response = this.client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        return response.body();
    }
}
