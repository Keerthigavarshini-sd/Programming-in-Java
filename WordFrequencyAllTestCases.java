import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequencyAllTestCases {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Edge Case 1: Empty input check
        if (!sc.hasNextLine()) {
            return;
        }
        String str = sc.nextLine().trim();
        if (str.isEmpty()) {
            return;
        }

        // Edge Case 2: Punctuation (, . ! ?) remove panni, multiple spaces handle pannum
        String cleaned = str.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
        String[] words = cleaned.trim().split("\\s+");

        // LinkedHashMap -> First appearance order-la words-ah store pannum
        Map<String, Integer> map = new LinkedHashMap<>();

        for (String w : words) {
            if (!w.isEmpty()) {
                map.put(w, map.getOrDefault(w, 0) + 1);
            }
        }

        // Print word count & find most repeated word
        String maxWord = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());

            // '>' use panna, tie vandha first vandha word-ah retain pannum
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxWord = entry.getKey();
            }
        }

        System.out.println("Most repeated word is " + maxWord);
        sc.close();
    }
}
