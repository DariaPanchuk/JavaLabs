import java.util.Scanner;

public class TranslateApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();
        String filename = "dictionary.txt";

        System.out.println("--- Консольний Перекладач (EN -> UA) ---");
        translator.loadFromFile(filename);

        System.out.println("\nБажаєте додати нові слова у словник? (+/-)");
        String choice = scanner.nextLine();

        boolean dictionaryChanged = false;

        while (choice.equalsIgnoreCase("+")) {
            System.out.print("Введіть слово англійською: ");
            String eng = scanner.nextLine();

            if (translator.containsWord(eng)) {
                System.out.println(">>> Увага: Слово '" + eng + "' вже є у словнику! Пропускаємо.");
            } else {
                System.out.print("Введіть переклад українською: ");
                String ukr = scanner.nextLine();

                translator.addWord(eng, ukr);
                dictionaryChanged = true;
                System.out.println("Пару додано!");
            }

            System.out.println("Додати ще? (+/-)");
            choice = scanner.nextLine();
        }

        if (dictionaryChanged) {
            translator.saveToFile(filename);
        }

        while (true) {
            System.out.println("\n--- Режим перекладу ---");
            System.out.println("Введіть фразу англійською (або '*' для завершення):");
            String inputPhrase = scanner.nextLine();

            if (inputPhrase.equalsIgnoreCase("*")) {
                System.out.println("До побачення!");
                break;
            }

            String result = translator.translatePhrase(inputPhrase);
            System.out.println("Переклад українською:");
            System.out.println("> " + result);
        }

        scanner.close();
    }
}