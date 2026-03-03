import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    /**
     * Utility method to build character patterns using HashMap
     */
    public static Map<Character, String[]> buildCharacterPatterns() {

        Map<Character, String[]> patternMap = new HashMap<>();

        String[] O = {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };

        String[] P = {
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        };

        String[] S = {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        };

        patternMap.put('O', O);
        patternMap.put('P', P);
        patternMap.put('S', S);

        return patternMap;
    }

    /**
     * Utility method to render banner message
     */
    public static void renderBanner(String message, Map<Character, String[]> patternMap) {

        for (int row = 0; row < 7; row++) {

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < message.length(); i++) {

                char ch = message.charAt(i);
                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    sb.append(pattern[row]).append("  ");
                }
            }

            System.out.println(sb.toString());
        }
    }

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = buildCharacterPatterns();

        String word = "OOPS";

        renderBanner(word, patternMap);
    }
}