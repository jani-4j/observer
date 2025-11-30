package edu.io.logic;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import org.json.JSONArray;
import org.json.JSONObject;

public class HttpDataSource implements DataSource {

    public DataPack getData() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.metals.live/v1/spot/platinum"))
                .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("Kod HTTP: " + response.statusCode());
            }

            String body = response.body();
            JSONArray array = new JSONArray(body);
            JSONObject obj = array.getJSONObject(0);
            double price = obj.getDouble("price");
            long timestamp = System.currentTimeMillis() / 1000;

            return new DataPack(price, timestamp);

        } catch (Exception e) {
            System.out.println("Błąd pobierania danych: " + e.getMessage());
            return new DataPack(0, 0);
        }
    }
}
