package cache;

public class CacheEntry {

    private String locator;
    private int failCount;
    private long lastUpdated;

    public CacheEntry() {}

    public CacheEntry(String locator) {
        this.locator = locator;
        this.failCount = 0;
        this.lastUpdated = System.currentTimeMillis();
    }

    public String getLocator() {
        return locator;
    }

    public int getFailCount() {
        return failCount;
    }

    public void incrementFailCount() {
        this.failCount++;
    }

    public boolean isValid() {
        return failCount < 3;
    }
}