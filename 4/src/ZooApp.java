import java.util.*;
import java.io.*;
import animals.*;
import cages.*;

public class ZooApp {
    private static Zoo zoo = new Zoo();
    private static final String FILE_NAME = "4/zoo.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Menu:");
            System.out.println("1 - Show zoo info");
            System.out.println("2 - Add cage");
            System.out.println("3 - Add animal to cage");
            System.out.println("4 - Remove animal from cage");
            System.out.println("5 - Save zoo to file");
            System.out.println("6 - Load zoo from file");
            System.out.println("7 - Delete zoo file"); 
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1" -> System.out.println(zoo);
                case "2" -> addNewCage(scanner);
                case "3" -> addAnimal(scanner);
                case "4" -> removeAnimal(scanner);
                case "5" -> {
                    try {
                        zoo.saveZoo(FILE_NAME);
                        System.out.println("Zoo saved to " + FILE_NAME + "\n");
                    } catch (Exception e) {
                        System.out.println("Error saving zoo: " + e.getMessage() + "\n");
                    }
                }
                case "6" -> {
                    try {
                        zoo = Zoo.loadZoo(FILE_NAME);
                        System.out.println("Zoo loaded from " + FILE_NAME + "\n");
                    } catch (Exception e) {
                        System.out.println("Error l6oading zoo: " + e.getMessage() + "\n");
                    }
                }
                case "7" -> deleteZooFile();
                case "0" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }
    
    private static void addNewCage(Scanner scanner) {
        System.out.print("Enter cage type (1 - Bird, 2 - Lion, 3 - Artiodactyl): ");
        String type = scanner.nextLine().trim();
        System.out.print("Enter capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine().trim());

        switch (type) {
            case "1" -> zoo.addCage(new BirdCage(capacity));
            case "2" -> zoo.addCage(new LionCage(capacity));
            case "3" -> zoo.addCage(new ArtiodactylCage(capacity));
            default -> System.out.println("Invalid cage type.\n");
        }
        System.out.println("Cage added!");
    }

    private static void addAnimal(Scanner scanner) {
        if (zoo.getCages().isEmpty()) {
            System.out.println("No cages available! Add a cage first.");
            return;
        }

        System.out.println("Cages:");
        for (int i = 0; i < zoo.getCages().size(); i++) {
            System.out.println(i + " - " + zoo.getCages().get(i));
        }

        System.out.print("Choose cage number: ");
        int cageIndex = Integer.parseInt(scanner.nextLine().trim());
        if (cageIndex < 0 || cageIndex >= zoo.getCages().size()) {
            System.out.println("Invalid cage number.");
            return;
        }

        Cage<? extends Animal> cage = zoo.getCages().get(cageIndex);

        System.out.print("Select animal type (1 - Eagle, 2 - Lion, 3 - Zebra, 4 - Giraffe): ");
        String type = scanner.nextLine().trim();

        System.out.print("Enter animal name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter animal age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        try {
            switch (type) {
                case "1" -> {
                    if (cage instanceof BirdCage birdCage) {
                        birdCage.addAnimal(new Eagle(name, age));
                    } else {
                        System.out.println("Selected cage is not suitable for Eagle.");
                        return;
                    }
                }
                case "2" -> {
                    if (cage instanceof LionCage lionCage) {
                        lionCage.addAnimal(new Lion(name, age));
                    } else {
                        System.out.println("Selected cage is not suitable for Lion.");
                        return;
                    }
                }
                case "3" -> {
                    if (cage instanceof ArtiodactylCage artiodactylCage) {
                        artiodactylCage.addAnimal(new Zebra(name, age));
                    } else {
                        System.out.println("Selected cage is not suitable for Zebra.");
                        return;
                    }
                }
                case "4" -> {
                    if (cage instanceof ArtiodactylCage artiodactylCage) {
                        artiodactylCage.addAnimal(new Giraffe(name, age));
                    } else {
                        System.out.println("Selected cage is not suitable for Giraffe.");
                        return;
                    }
                }
                default -> {
                    System.out.println("Invalid animal type.");
                    return;
                }
            }
            System.out.println("Animal added!");
        } catch (Errors.CageFull e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    private static void removeAnimal(Scanner scanner) {
        if (zoo.getCages().isEmpty()) {
            System.out.println("Zoo is empty.");
            return;
        }

        System.out.println("Cages:");
        for (int i = 0; i < zoo.getCages().size(); i++) {
            System.out.println(i + " - " + zoo.getCages().get(i));
        }

        System.out.print("Choose cage number: ");
        int cageIndex = Integer.parseInt(scanner.nextLine().trim());
        if (cageIndex < 0 || cageIndex >= zoo.getCages().size()) {
            System.out.println("Invalid cage number.");
            return;
        }

        Cage<? extends Animal> cage = zoo.getCages().get(cageIndex);

        System.out.print("Enter animal name to remove: ");
        String name = scanner.nextLine().trim();

        try {
            cage.removeAnimalByName(name);
            System.out.println("Animal removed!");
        } catch (Errors.AnimalNotFound e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteZooFile() {
        File file = new File(FILE_NAME);

        if (file.exists()) {
            if (file.delete()) {
                System.out.println("File " + FILE_NAME + " has been deleted successfully.");
            } else {
                System.out.println("Failed to delete the file. It might be open or protected.");
            }
        } else {
            System.out.println("File " + FILE_NAME + " does not exist, nothing to delete.");
        }
    }
}