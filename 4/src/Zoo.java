import java.util.*;
import java.io.*;
import animals.*;
import cages.*;

public class Zoo implements Serializable {
    private List<Cage<? extends Animal>> cages = new ArrayList<>();

    public void addCage(Cage<? extends Animal> cage) {
        cages.add(cage);
    }

    public int getCountOfAnimals() {
        int count = 0;
        for (Cage<? extends Animal> cage : cages) {
            count += cage.getCurrentSize();
        }
        return count;
    }

    public List<Cage<? extends Animal>> getCages() {
        return cages;
    }

    public void saveZoo(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        } catch (IOException e) {
            throw e;
        }
    }

    public static Zoo loadZoo(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Zoo) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw e;
        }
    }

    @Override
    public String toString() {
        List<? extends Animal> allAnimals = cages.stream()
                .flatMap(cage -> cage.getAnimals().stream())
                .toList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Zoo").append("\n");
        stringBuilder.append("Total Animals: ").append(getCountOfAnimals()).append("\n");
        stringBuilder.append("Animal List: ").append("\n");
        for (Animal animal : allAnimals) {
                stringBuilder.append("  - ").append(animal.getClass().getSimpleName()).append(" ").append(animal.getName()).append(" ").append(animal.getAge()).append("\n");
            }
        stringBuilder.append("Cages:\n");
        for (Cage<? extends Animal> cage : cages) {
            stringBuilder.append("  ").append(cage).append("\n");
        }
        return stringBuilder.toString();
    }
}