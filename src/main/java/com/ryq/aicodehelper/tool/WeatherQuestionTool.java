package com.ryq.aicodehelper.tool;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class WeatherQuestionTool {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final HttpClient httpClient = HttpClient.newHttpClient();

    @Tool(name = "searchWeather", value = "Retrieves weather information for a given location. Use this tool when the user asks for the weather in a given city.")
    public String searchWeather(@P(value = "the keyword to search") String keyword) {
        try {
            String encodedCity = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            String geocodingUrl = "https://geocoding-api.open-meteo.com/v1/search?name=" + encodedCity + "&count=1";
            String geocodingResponse = get(geocodingUrl);
            JsonNode geocodingJson = objectMapper.readTree(geocodingResponse);
            JsonNode results = geocodingJson.get("results");
            if (results == null || results.isEmpty()) {
                return "Not found: " + keyword;
            }
            double latitude = results.get(0).get("latitude").asDouble();
            double longitude = results.get(0).get("longitude").asDouble();
            String resolvedName = results.get(0).get("name").asText();

            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude
                    + "&longitude=" + longitude + "&current_weather=true";
            String weatherResponse = get(weatherUrl);
            JsonNode weatherJson = objectMapper.readTree(weatherResponse);
            JsonNode currentWeather = weatherJson.get("current_weather");

            return resolvedName + " weather:\n"
                    + "Temperature: " + currentWeather.get("temperature").asText() + " C\n"
                    + "Wind speed: " + currentWeather.get("windspeed").asText() + " km/h\n"
                    + "Weather code: " + currentWeather.get("weathercode").asText();
        } catch (Exception e) {
            log.error("Failed to get weather", e);
            return "Failed: " + e.getMessage();
        }
    }

    private String get(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        return httpClient.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
}
