package ai;

public class PromptBuilder {

    public static String build(String failedLocator, String dom) {

        // reduce DOM size
        dom = dom.replaceAll("\\s+", " ");
        dom = dom.substring(0, Math.min(dom.length(), 3000));

        return """
        You are a test automation expert.

        Task:
        Find locators for a clickable element.

        Rules:
        - Element MUST exist in HTML
        - Prefer visible text or stable attributes
        - Do NOT hallucinate
        - Return 3 alternative locators

        Output ONLY JSON:
        {"locators":["locator1","locator2","locator3"]}

        FAILED_LOCATOR:
        %s

        HTML:
        %s
        """.formatted(failedLocator, dom);
    }
}