package ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import static ai.LocatorHealer.extractJson;

public class AILocatorService {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static String generateLocator(String description) {

        String aiResponse = callLLM(description);

        try {
            JsonNode node = mapper.readTree(aiResponse);

            if (node.has("locator")) {
                return node.get("locator").asText().trim();
            } else {
                throw new RuntimeException("Missing 'locator' field: " + aiResponse);
            }

        } catch (Exception e) {
            throw new RuntimeException("Invalid AI response: " + aiResponse, e);
        }
    }

    private static String callLLM(String description) {
        try {

            ObjectMapper mapper = new ObjectMapper();

            String prompt = """
                    Return ONLY valid JSON:
                    {"locator":"Playwright locator"}
                    
                    Rules:
                    - Prefer visible text using :has-text()
                    - Use exact attributes
                    - No explanation
                    
                    Element: %s
                    """.formatted(description);

            // ✅ Build JSON safely
            com.fasterxml.jackson.databind.node.ObjectNode requestJson = mapper.createObjectNode();
            requestJson.put("model", "mistral");
            requestJson.put("prompt", prompt);
            requestJson.put("stream", false);

            String requestBody = mapper.writeValueAsString(requestJson);

            var request = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(java.net.http.HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            var client = java.net.http.HttpClient.newHttpClient();
            var response = client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());

            System.out.println("RAW LLM RESPONSE: " + response.body());

            JsonNode root = mapper.readTree(response.body());

            String llmText = root.get("response").asText();

            String json = extractJson(llmText);

            JsonNode locatorNode = mapper.readTree(json);

            if (locatorNode.has("locator")) {
                return locatorNode.get("locator").asText();
            }

            throw new RuntimeException("Missing locator: " + locatorNode);

        } catch (Exception e) {
            throw new RuntimeException("LLM call failed", e);
        }
    }

}