package ask.ai;

import ask.ai.LocatorHealer;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Page;

import java.io.File;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LocatorManager {

    private static final String FILE_PATH = "locators.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    private static final Map<String, LocatorEntry> store = new ConcurrentHashMap<>();

    // toggle this
    private static final boolean AUTO_UPDATE = true;

    static {
        load();
    }

    // 🔹 MAIN METHOD
    public static String resolve(Page page, String key) {

        LocatorEntry entry = store.get(key);

        if (entry == null) {
            throw new RuntimeException("No locator found for key: " + key);
        }

        // 1. Try primary
        if (exists(page, entry.primary)) {
            return entry.primary;
        }

        System.out.println("❌ Primary failed: " + entry.primary);

        // 2. Try fallbacks
        for (String fb : entry.fallbacks) {
            if (exists(page, fb)) {
                System.out.println("⚡ Using fallback: " + fb);
                return fb;
            }
        }

        // 3. AI healing
        List<String> healed = LocatorHealer.heal(entry.primary, page.content());

        for (String h : healed) {
            if (exists(page, h)) {
                System.out.println("🤖 AI healed: " + h);

                if (AUTO_UPDATE) {
                    update(key, h, entry);
                }

                return h;
            }
        }

        throw new RuntimeException("No valid locator found for key: " + key);
    }

    // 🔹 UPDATE JSON SAFELY
    private static void update(String key, String newLocator, LocatorEntry entry) {

        if (!entry.primary.equals(newLocator)) {
            entry.fallbacks.add(entry.primary);
            entry.primary = newLocator;

            save();
            System.out.println("💾 Locator updated in JSON: " + key);
        }
    }

    // 🔹 VALIDATION
    private static boolean exists(Page page, String locator) {
        try {
            return page.locator(locator).count() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    // 🔹 LOAD FILE
    private static void load() {
        try {
            File file = new File(FILE_PATH);

            if (file.exists()) {
                Map<String, LocatorEntry> data = mapper.readValue(
                        file,
                        new TypeReference<Map<String, LocatorEntry>>() {}
                );
                store.putAll(data);
                System.out.println("📂 Loaded locators.json");
            }

        } catch (Exception e) {
            System.out.println("⚠️ Failed to load locators: " + e.getMessage());
        }
    }

    // 🔹 SAVE FILE
    private static void save() {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(FILE_PATH), store);
        } catch (Exception e) {
            System.out.println("⚠️ Failed to save locators: " + e.getMessage());
        }
    }

    // 🔹 INNER CLASS
    public static class LocatorEntry {
        public String primary;
        public List<String> fallbacks = new ArrayList<>();

        public LocatorEntry() {}

        public LocatorEntry(String primary) {
            this.primary = primary;
        }
    }
}