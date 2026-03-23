package backend.services;

import backend.Helpers;
import backend.StarWarsHttpClient;

public class PeopleService {
    StarWarsHttpClient starWarsClient;
    String baseUrl;

    public PeopleService(StarWarsHttpClient starWarsClient, String baseUrl) {
        this.starWarsClient = starWarsClient;
        this.baseUrl = Helpers.normalizeBaseURL(baseUrl);
    }

    public String getPerson(int id) {
        try {
            String resp = starWarsClient.get(baseUrl + String.valueOf(id));
            return resp;
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }
}
