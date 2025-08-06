package testtask;

import java.util.*;

public class RecoverText {

    private static final Dictionary dictionary = new Dictionary("words_alpha.txt");
    private static final Map<Integer, Set<String>> dict = dictionary.getDict();
    private static final List<String> candidates = new ArrayList<>();
    private static final int MAX_WORD_LENGTH = 15;


    public static void main(String[] args) {
        System.out.println(restoreString(
                "A***ew*sbegninignt*g*tv***tried*f*s***ing*y*e*srtseionthebnkaadnofvhaingntohnigtod*"
        ));
    }

    public static String restoreString(String text) {
        if (text.isEmpty()) return "";
        int index = 0;
        while (index < text.length()) {
            String word = findNextWord(text, index);
            if (!word.isEmpty()) {
                candidates.add(word);
                index += word.replace(" ", "").length();
            } else {
                index++;
            }
        }

        return String.join(" ", candidates);
    }

    private static String findNextWord(String text, int startIndex) {
        int maxLen = Math.min(MAX_WORD_LENGTH, text.length() - startIndex);

        for (int len = maxLen; len >= 1; len--) {
            String segment = text.substring(startIndex, startIndex + len);

            String word = findMatchingWord(segment);
            if (!word.isEmpty()) {
                return word;
            }
        }

        return "";
    }
    private static String findMatchingWord(String segment) {

        Set<String> candidates = dict.get(segment.length());
        if (candidates == null) return "";

        Map<Character, Integer> charCountSegment = getCharacterCountMap(segment.replace("*", ""));
        long wildcardCount = segment.chars().filter(ch -> ch == '*').count();

        for (String word : candidates) {
            if (matchesWithWildcard(segment, word.replace(" ", ""), charCountSegment, wildcardCount)) {
                return word;
            }
        }
        return "";
    }

    private static Map<Character, Integer> getCharacterCountMap(String segment) {
        Map<Character, Integer> lettersCountMap = new HashMap<>();
        for (char currentChar : segment.toCharArray()) {
            lettersCountMap.put(currentChar, lettersCountMap.getOrDefault(currentChar, 0) + 1);
        }
        return lettersCountMap;
    }

    private static boolean matchesWithWildcard(String segment, String word,
                                               Map<Character, Integer> segCount, long wildcards) {
        if (segment.length() != word.length()) return false;

        Map<Character, Integer> wordMap = getCharacterCountMap(word);
        long remainingWildcards = wildcards;

        for (char ch : wordMap.keySet()) {
            int needed = wordMap.get(ch);
            int available = segCount.getOrDefault(ch, 0);

            if (needed > available) {
                int deficit = needed - available;
                if (deficit <= remainingWildcards) {
                    remainingWildcards -= deficit;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
