package ask.ai;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LocatorCache {

    private static final String FILE_PATH = "locator-cache.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    // in-memory cache
    private static final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();

    static {
        loadFromFile();
    }

    // 🔹 Get locator
    public static String get(String key) {
        return cache.get(key);
    }

    // 🔹 Put locator and persist
    public static void put(String key, String value) {
        cache.put(key, value);
        saveToFile();
    }

    // 🔹 Load cache from file at startup
    private static void loadFromFile() {
        try {
            File file = new File(FILE_PATH);

            if (file.exists()) {
                Map<String, String> data = mapper.readValue(
                        file,
                        new TypeReference<Map<String, String>>() {}
                );
                cache.putAll(data);
                System.out.println("📂 Loaded locator cache from file");
            }

        } catch (Exception e) {
            System.out.println("⚠️ Failed to load cache file: " + e.getMessage());
        }
    }

    // 🔹 Save cache to file
    private static void saveToFile() {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(FILE_PATH), cache);

        } catch (Exception e) {
            System.out.println("⚠️ Failed to save cache file: " + e.getMessage());
        }
    }

    // 🔹 Optional: clear cache
    public static void clear() {
        cache.clear();
        saveToFile();
    }
}