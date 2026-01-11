import java.io.*;
import java.util.*;

public class Translator {
    private Map<String, String> dictionary;

    public Translator() {
        this.dictionary = new HashMap<>();
    }

    public void addWord(String englishWord, String ukrainianWord) {
        String cleanWord = ukrainianWord.trim().replaceAll("\\s*,\\s*", ",");
        dictionary.put(englishWord.trim().toLowerCase(), cleanWord);
    }

    public String translatePhrase(String phrase) {
        StringBuilder translatedPhrase = new StringBuilder();
        String[] words = phrase.trim().split("\\s+");

        for (String word : words) {
            String punctuation = "";
            String baseWord = word;

            if (word.matches(".*[.,!?;:]$")) {
                punctuation = word.substring(word.length() - 1);
                baseWord = word.substring(0, word.length() - 1);
            }

            String key = baseWord.toLowerCase();
            String translation = dictionary.get(key);

            if (translation == null) {
                translation = baseWord; 
            }

            if (translation.contains(",")) {
                translation = "[" + translation.replace(",", "/") + "]";
            }

            translatedPhrase.append(translation).append(punctuation).append(" ");
        }
        return translatedPhrase.toString().trim();
    }
    
    public void saveToFile(String filename) {
        File file = new File(filename);

        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (Map.Entry<String, String> entry : dictionary.entrySet()) {
                String key = entry.getKey().trim();
                String value = entry.getValue().trim().replaceAll("\\s*,\\s*", ",");
                writer.println(key + ":" + value);
            }
            System.out.println("Словник успішно збережено у " + filename);
        } catch (IOException e) {
            System.out.println("Помилка запису файлу: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("Файл словника ще не створено. Починаємо з чистого аркуша.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    dictionary.put(key, value);
                }
            }
            System.out.println("Словник завантажено! Кількість слів: " + dictionary.size());
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    public boolean containsWord(String englishWord) {
        return dictionary.containsKey(englishWord.trim().toLowerCase());
    }
}