import java.util.*;
import java.util.regex.*;

public class Journal {
    private static void addEntry(Scanner scanner, List<JournalEntry> journal) {
        String lastName = validate(scanner, "Last name:", "^[A-Z][a-z]+$", "Invalid last name.");
        String firstName = validate(scanner, "First name:", "^[A-Z][a-z]+$", "Invalid first name.");
        String birthDate = validate(scanner, "Birth date (YYYY MM DD):", "^\\d{4} \\d{2} \\d{2}$", "Invalid birth date.");
        String phone = validate(scanner, "Phone number:", "^0\\d{9}$", "Invalid phone number.");
        String street = validate(scanner, "Street:", "^[A-Za-z0-9 ]{4,}$", "Invalid street name.");
        String house = validate(scanner, "House number:", "^\\d+$", "Invalid house number.");
        String apartment = validate(scanner, "Apartment number:", "^\\d+$", "Invalid apartment number.");
        journal.add(new JournalEntry(lastName, firstName, birthDate, phone, street, house, apartment));
    }

    private static String validate(Scanner scanner, String text, String regex, String errorMsg) {
        Pattern pattern = Pattern.compile(regex);

        while (true) {
            System.out.print(text + " ");
            String userInput = scanner.nextLine().trim();

            if (pattern.matcher(userInput).matches()) {
                return userInput;
            }

            System.out.println(errorMsg);
        }
    }

    private static void printAll(List<JournalEntry> journal) {
        if (journal.isEmpty()) {
            System.out.println("Journal is empty.\n");
            return;
        }
        
        System.out.println("Journal Entries:");
        for (JournalEntry entry : journal) {
            System.out.println(entry);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<JournalEntry> journal = new ArrayList<>();
        while (true) {
            System.out.println("Menu:");
            System.out.println("1 - Add a new entry");
            System.out.println("2 - Show all entries");
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1" -> addEntry(scanner, journal);
                case "2" -> printAll(journal);
                case "0" -> {
                    System.out.println("Bye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}
