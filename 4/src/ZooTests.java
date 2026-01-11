import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.Assert;
import static org.junit.jupiter.api.Assertions.*;


import java.io.*;
import animals.*;
import cages.*;

public class ZooTests {
    private Zoo zoo;

    @BeforeEach
    public void setUp() {
        zoo = new Zoo();
    }

    @AfterEach
    public void tearDown() {
        System.out.println("Test completed.");
    }

    @Test
    public void testAddingDifferentAnimalsToCages() throws Errors.CageFull {
        System.out.println("Starting test: testAddingDifferentAnimalsToCages");
        LionCage lionCage = new LionCage(2);
        lionCage.addAnimal(new Lion("Simba", 4));
        lionCage.addAnimal(new Lion("Nala", 3));
        zoo.addCage(lionCage);

        BirdCage birdCage = new BirdCage(5);
        birdCage.addAnimal(new Eagle("Eaglesias", 2));
        zoo.addCage(birdCage);

        ArtiodactylCage artiodactylCage = new ArtiodactylCage(3);
        artiodactylCage.addAnimal(new Zebra("Marty", 5));
        artiodactylCage.addAnimal(new Giraffe("Melman", 6));
        zoo.addCage(artiodactylCage);

        assertEquals(5, zoo.getCountOfAnimals(), "Total number of animals in the zoo should be 5");
        assertEquals(2, lionCage.getCurrentSize(), "Lion cage should have 2 lions");
        assertEquals(1, birdCage.getCurrentSize(), "Bird cage should have 1 eagle");
        assertEquals(2, artiodactylCage.getCurrentSize(), "Artiodactyl cage should have 2 animals");
    }

    @Test
    public void testCageOverflow() throws Errors.CageFull {
        System.out.println("Starting test: testCageOverflow");
        LionCage lionCage = new LionCage(1);
        lionCage.addAnimal(new Lion("Mufasa", 7));
        zoo.addCage(lionCage);

        try {
            lionCage.addAnimal(new Lion("Scar", 6));
            Assert.fail("Expected CageFull exception");
        } catch (Errors.CageFull e) {
            assertEquals("Cage is full!", e.getMessage());
        }

        assertEquals(1, lionCage.getCurrentSize(), "Lion cage should have only 1 lion after overflow attempt");
    }

    @Test
    public void testAnimalRemoval() throws Errors.CageFull, Errors.AnimalNotFound {
        System.out.println("Starting test: testAnimalRemoval");
        BirdCage birdCage = new BirdCage(3);
        birdCage.addAnimal(new Eagle("Freedom", 3));
        birdCage.addAnimal(new Eagle("Sky", 4));
        zoo.addCage(birdCage);

        birdCage.removeAnimalByName("Sky");

        assertEquals(1, birdCage.getCurrentSize(), "Bird cage should have 1 eagle after removal");

        try {
            birdCage.removeAnimalByName("Sky");
            Assert.fail("Expected AnimalNotFound exception");
        } catch (Errors.AnimalNotFound e) {
            assertEquals("Animal 'Sky' not found", e.getMessage());
        }
    }

    @Test
    public void testZooSerialization() throws Errors.CageFull, IOException, ClassNotFoundException {
        System.out.println("Starting test: testZooSerialization");
        String testFileName = "test_zoo.txt";
        LionCage lionCage = new LionCage(2);
        lionCage.addAnimal(new Lion("Aslan", 10));
        zoo.addCage(lionCage);

        int animalsBeforeSave = zoo.getCountOfAnimals();

        zoo.saveZoo(testFileName);

        Zoo loadedZoo = Zoo.loadZoo(testFileName);

        assertEquals(animalsBeforeSave, loadedZoo.getCountOfAnimals(), "Loaded zoo should have the same number of animals");
        assertEquals("Aslan", loadedZoo.getCages().get(0).getAnimals().get(0).getName());

        new File(testFileName).delete();
    }
}