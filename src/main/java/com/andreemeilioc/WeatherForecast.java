package com.andreemeilioc;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class WeatherForecast {

    private static final Dotenv dotenv = Dotenv.load();
    private static final String apiUrl = dotenv.get("API_URL");
    private static final String apiKey = dotenv.get("API_KEY");
    private static final String city = dotenv.get("CITY_NAME");
    private static final String units = "metric";

    public static void main(String[] args) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl + "forecast?q=" + city + "&units=" + units + "&appid=" + apiKey))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode forecastItem = objectMapper.readTree(response.body());

            Map<String, String> outputForecast = new LinkedHashMap<>();

            for (JsonNode listItem : forecastItem.path("list")){
                LocalDate time = Instant.ofEpochSecond(listItem.path("dt").asLong())
                        .atZone(ZoneId.of("UTC"))
                        .toLocalDate();
                String formattedTime = time.format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy", Locale.ENGLISH));

                if (outputForecast.containsKey(formattedTime)) continue;

                outputForecast.put(
                        formattedTime,
                        listItem.path("main").path("temp").asDouble() + "°C"
                );
            }

            System.out.println("Weather Forecast:");
            for (String data: outputForecast.keySet()){
                System.out.println(data + ": " + outputForecast.get(data));
            }

        } catch (IOException | InterruptedException e) {
            System.out.println("Talking to the weather API was failed!");
        }
    }
}

