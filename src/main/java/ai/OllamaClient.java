package ai;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.*;
import java.util.Map;

public class OllamaClient {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static String ask(String prompt) {
        try {
            Map<String, Object> request = Map.of(
                    "model", "mistral",
                    "prompt", prompt,
                    "stream", false,
                    "options", Map.of("temperature", 0)
            );

            String body = mapper.writeValueAsString(request);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response =
                    HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());

            return response.body();

        } catch (Exception e) {
            throw new RuntimeException("Ollama call failed", e);
        }
    }
}