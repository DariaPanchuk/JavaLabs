import java.util.*;

public class FirstLambda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Write a sentence:");
        String line = scanner.hasNextLine() ? scanner.nextLine() : "";
        scanner.close();

        String[] words = line.trim().split("[^\\p{L}\\p{N}]+");

        String[] resultArray = Arrays.stream(words)
                .filter(word -> !word.isEmpty()) 
                .filter(word -> { 
                    for (int i = 0; i < word.length() - 1; i++) {
                        if (word.charAt(i) >= word.charAt(i + 1)) {
                            return false;
                        }
                    }
                    return true;
                })
                .toArray(String[]::new); 

        System.out.println("Results:");
        System.out.println(Arrays.toString(resultArray));
    }
}
