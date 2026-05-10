package ask.ai;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class OllamaClient {
    private static ObjectMapper objectMapper= new ObjectMapper();
    public static String askOllama(String prompt){
        HttpResponse<String> response=null;
        Map map= Map.of(
                "model", "mistral:latest",
                "prompt",prompt,
                "stream", false,
                "options", Map.of("temperature", 0)
        );
        try {
            String body = objectMapper.writeValueAsString(map);
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(new URI("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body)).build();
            response = HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return response.body();
    }


}
