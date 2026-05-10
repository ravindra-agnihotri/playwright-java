package ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public class LocatorHealer {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<String> heal(String failedLocator, String dom) {

        try {
            String prompt = PromptBuilder.build(failedLocator, dom);
            String raw = OllamaClient.ask(prompt);

            JsonNode root = mapper.readTree(raw);
            String responseText = root.get("response").asText().trim();

            String jsonOnly = extractJson(responseText);

            JsonNode json = mapper.readTree(jsonOnly);

            List<String> locators = new ArrayList<>();
            for (JsonNode node : json.get("locators")) {
                locators.add(node.asText());
            }

            return locators;

        } catch (Exception e) {
            throw new RuntimeException("AI parsing failed", e);
        }
    }

    static String extractJson(String text) {
        int start = text.indexOf("{");
        int end = text.lastIndexOf("}");

        if (start == -1 || end == -1) {
            throw new RuntimeException("No JSON found: " + text);
        }

        return text.substring(start, end + 1);
    }
}