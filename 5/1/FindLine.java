import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FindLine {
    public static void main(String[] args) {
        String filename = "5/1/text.txt";

        try (BufferedReader br = Files.newBufferedReader(Path.of(filename), StandardCharsets.UTF_8)) {
            String line;
            String maxWordsLine = "";
            int maxCount = 0;
            int lineNumber = 1;
            int bestLineNumber = -1;

            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                int currentCount = trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;

                if (currentCount > maxCount) {
                    maxCount = currentCount;
                    maxWordsLine = line;
                    bestLineNumber = lineNumber;
                }
                lineNumber++;
            }

            System.out.println("Line with the most words have " + maxCount + " words.");
            if (bestLineNumber != -1) {
                System.out.println("Line " + bestLineNumber + ": " + maxWordsLine);
            } else {
                System.out.println("(file is empty)");
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
