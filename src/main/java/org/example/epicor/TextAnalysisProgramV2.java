package org.example.epicor;

import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class TextAnalysisProgramV2 {

    // Predefined exclusion list (not exhaustive, just reasonable)
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            // Articles
            "a", "an", "the",
            // Conjunctions
            "and", "or", "but", "nor", "yet", "so",
            // Prepositions (common ones)
            "in", "on", "at", "by", "for", "with", "about", "against", "between",
            "into", "through", "during", "before", "after", "above", "below", "to",
            "from", "up", "down", "over", "under", "of","as",
            // Pronouns
            "i", "me", "my", "mine", "you", "your", "yours", "he", "him", "his",
            "she", "her", "hers", "it", "its", "we", "our", "ours", "they", "them",
            "their", "theirs", "that","this","there","s","which",
            // Modal verbs and forms of "to be"
            "is", "was", "were", "are", "am", "be", "been", "being",
            "do", "does", "did", "doing", "will", "would", "shall", "should",
            "can", "could", "may", "might", "must", "as", "all","had","have"
    ));

    public static void main(String[] args) {
        try {
            // Source file (use local if already downloaded)
            String fileUrl = "https://www.gutenberg.org/files/2701/2701-0.txt";
            String fileName = "moby.txt";

            // Download file if not present
            Path filePath = Paths.get(fileName);
            if (!Files.exists(filePath)) {
                System.out.println("Downloading moby.txt...");
                try (InputStream in = new URL(fileUrl).openStream()) {
                    Files.copy(in, filePath);
                }
            }

            // Read file into string
            String text = Files.readString(filePath);

            // Analyze
            analyzeText(text);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void analyzeText(String text) {
        Map<String, Integer> wordCount = new HashMap<>();

        // Split by non-letters, only keep alphabetic words
        String[] words = text.toLowerCase().split("[^a-z]+");

        for (String word : words) {
            if (word.isEmpty()) continue;

            // Remove trailing "'s"
            if (word.endsWith("s") && word.length() > 1 && word.charAt(word.length() - 2) == '\'') {
                word = word.substring(0, word.length() - 2);
            }

            // Filter stop words
            if (!STOP_WORDS.contains(word)) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }

        // --- Results ---
        int totalWords = wordCount.values().stream().mapToInt(Integer::intValue).sum();
        System.out.println("Total Word Count (excluding stop words): " + totalWords);

        System.out.println("\nTop 5 Most Frequent Words:");
        wordCount.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(5)
                .forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));

        System.out.println("\nFirst 50 Unique Words (alphabetical):");
        wordCount.keySet().stream()
                .sorted()
                .limit(50)
                .forEach(System.out::println);
    }
}