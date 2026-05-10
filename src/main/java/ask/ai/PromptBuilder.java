package ask.ai;

public class PromptBuilder {

   /* public static String build(String failedLocator,String dom){
        // reduce DOM size
        dom = dom.replaceAll("\\s+", " ");
        dom = dom.substring(0, Math.min(dom.length(), 3000));

        return """
You are a strict automation engine that outputs ONLY valid JSON.

TASK:
Find reliable Playwright locators for a clickable element.

HARD RULES (must follow):
- Only use attributes that actually exist in the provided HTML
- If an attribute (like id, data-testid, name) is not present, DO NOT use it
- Do NOT guess or invent values
- you can use Xpths
- Every locator must match at least one element in the HTML

PRIORITY (use in this order, only if present):
1. id (#id)
2. data-testid
3. name or role
4. visible text (text=)

AVOID:
- nth-child
- index-based selectors
- dynamic classes

OUTPUT:
- Return ONLY valid JSON
- No explanation, no extra text
- Properly closed brackets

FORMAT:
{"locators":["locator1","locator2","locator3"]}

HTML:
%s
"""
        .formatted(failedLocator, dom);
    }*/

    public static String build(String failedLocator, String dom, String elements) {
        return """
You are a machine that extracts locators.

DO NOT explain anything.
DO NOT describe the HTML.
DO NOT summarize.
DO NOT output any text except JSON.

TASK:
Find locators for a clickable element.

STRICT RULES:
- Output ONLY valid JSON
- No sentences, no explanation
- No markdown
- No extra text before or after JSON
- If rules are violated, output is invalid

FORMAT:
{"locators":["value1","value2","value3"]}

HTML:
%s
""".formatted(failedLocator, elements, dom);
    }
    }
