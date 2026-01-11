import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class TagCounter {
    public static void main(String[] args) {
        String targetUrl = "https://en.wikipedia.org/wiki/Caesar_cipher";

        System.out.println("Analyzing URL: " + targetUrl);
        
        try {
            Map<String, Integer> tagFrequencyMap = countTagsFromUrl(targetUrl);

            System.out.println("\nA. Sorted by Tag Name");
            tagFrequencyMap.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey()) 
                    .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

            System.out.println("\nB. Sorted by Frequency");
            tagFrequencyMap.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue()) 
                    .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        } catch (IOException e) {
            System.err.println("Error reading from URL: " + e.getMessage());
        }
    }

    private static Map<String, Integer> countTagsFromUrl(String urlString) throws IOException {
        Map<String, Integer> tagCounts = new HashMap<>();
        URL url = URI.create(urlString).toURL();
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");

        try (BufferedReader networkReader = new BufferedReader(
                new InputStreamReader(connection.getInputStream()))) { 

            String htmlLine;
            Pattern tagPattern = Pattern.compile("<([a-zA-Z][a-zA-Z0-9]*)\\b");

            while ((htmlLine = networkReader.readLine()) != null) {
                Matcher tagMatcher = tagPattern.matcher(htmlLine);

                while (tagMatcher.find()) {
                    String tagName = tagMatcher.group(1).toLowerCase();
                    tagCounts.put(tagName, tagCounts.getOrDefault(tagName, 0) + 1);
                }
            }
        }
        return tagCounts;
    }
}
