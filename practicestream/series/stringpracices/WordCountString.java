package practicestream.series.stringpracices;

import java.util.HashMap;
import java.util.Map;

public class WordCountString {

    public static void main(String[] args) {
        wordCountData("my name is ketan kanoje");
        wordCountData("I love my india");
        wordCountData("my name is ketan my name"); // sample with duplicates
    }

    private static void wordCountData(String data) {
        String[] newData = data.toLowerCase().split(" ");

        Map<String, Integer> mp = new HashMap<>();
        for (String s : newData) {
            mp.put(s, mp.getOrDefault(s, 0) + 1);
        }
        System.out.println("\nInput: " + data);
        boolean found = false;

        for (Map.Entry<String, Integer> entry : mp.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No duplicate words found.");
        }
    }
}