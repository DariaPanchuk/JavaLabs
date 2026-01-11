import java.util.*;

public class First {
    private static boolean isSuitableWord(String word) {
        for (int i = 0; i < word.length() - 1; i++) {
            if (word.charAt(i) >= word.charAt(i + 1)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Write a sentence:");
        String line = scanner.hasNextLine() ? scanner.nextLine() : "";
        scanner.close();

        String[] words = line.trim().split("[^\\p{L}\\p{N}]+");
        
        List<String> resultList = new ArrayList<>();

        for (String word : words) {
            if (!word.isEmpty() && isSuitableWord(word)) {
                resultList.add(word);
            }
        }

        String[] resultArray = resultList.toArray(new String[0]);
        System.out.println("Results:");
        System.out.println(Arrays.toString(resultArray));
    }
}