package com.example.demo.artificial_intelligent.config_chat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class ChatService {

    @Value("${groq.api.key}")
    private String apiKey;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String chat(String message) {
        try {

            String url = "https://api.groq.com/openai/v1/responses";

            String body = """
            {
              "model": "openai/gpt-oss-20b",
              "input": "%s"
            }
            """.formatted(message.replace("\"", "\\\""));
            System.out.println("API KEY = " + apiKey);

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Status: " + response.statusCode());
            System.out.println("Body: " + response.body());

            if (response.statusCode() != 200) {
                return "Error: " + response.body();
            }

            return extractText(response.body());

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private String extractText(String json) {
        try {
            JsonNode root = objectMapper.readTree(json);

            // Groq Responses API format
            return root.path("output")
                    .get(0)
                    .path("content")
                    .get(0)
                    .path("text")
                    .asText("No response");

        } catch (Exception e) {
            return "Parse error: " + e.getMessage();
        }
    }
}