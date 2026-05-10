package ask.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.microsoft.playwright.Page;
import factory.PageManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;



public class LocatorHealer extends PageManager {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<String> heal(String failedLocator, String dom) {

        try {
            String elements = extractAttributes(page.get());

            String prompt = PromptBuilder.build(failedLocator, dom, elements);
            String raw = OllamaClient.askOllama(prompt);

            // STEP 1: Parse outer response
            JsonNode root = mapper.readTree(raw);

            String responseText = root.get("response").asText();

            System.out.println("🔍 RAW AI RESPONSE:\n" + responseText);

            // STEP 2: Clean + extract JSON
            ArrayList<String> jsonOnly = extractJson(responseText);

            System.out.println("✅ CLEAN JSON:\n" + jsonOnly);

            // STEP 3: Parse inner JSON


            return jsonOnly;

        } catch (Exception e) {
            throw new RuntimeException("AI parsing failed", e);
        }
    }

    // 🔥 CRITICAL FIX
    /*private static String extractJson(String text) {

        text = text.trim();

        int start = text.indexOf("{");
        int end = text.lastIndexOf("}");

        if (start == -1 || end == -1) {
            throw new RuntimeException("No JSON found: " + text);
        }

        String json = text.substring(start, end + 1);

        // 🔥 FIX: repair common LLM issues

        // 1. Missing closing array bracket
        if (json.contains("\"locators\"") && !json.contains("]")) {
            json = json.replace("}", "]]");
        }

        // 2. Trailing commas
        json = json.replaceAll(",\\s*}", "}");
        json = json.replaceAll(",\\s*]", "]");

        return json;
    }}*/
    private static String extractAttributes(Page page) {
        return page.evalOnSelectorAll("*", """
        els => els.slice(0, 200).map(e => ({
            tag: e.tagName,
            id: e.id,
            text: e.innerText,
            name: e.getAttribute("name"),
            testid: e.getAttribute("data-testid"),
            role: e.getAttribute("role")
        }))
    """).toString();
    }

public static ArrayList<String> extractJson(String json){
    System.out.println(json+ "  AI response");
    json=json.replaceAll("}","]}");
    Gson gson= new Gson();
    HashMap<String, ArrayList<String>> mappedJson=gson.fromJson(json, HashMap.class);
    System.out.println(mappedJson.get("locators"));
    return mappedJson.get("locators");

}
}