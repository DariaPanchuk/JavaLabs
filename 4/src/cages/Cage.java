package cages;

import java.util.*;
import java.io.Serializable;
import animals.Animal;

public abstract class Cage<T extends Animal> implements Serializable {
    private List<T> animals;
    private int capacity;
    private String label;

    public Cage(int capacity, String label) {
        this.capacity = capacity;
        this.label = label;
        this.animals = new ArrayList<>();
    }

    public void addAnimal(T animal) throws Errors.CageFull {
        if (animals.size() < capacity) {
            animals.add(animal);
        } else {
            throw new Errors.CageFull("Cage is full!");
        }
    }

    public void removeAnimalByName(String name) throws Errors.AnimalNotFound {
        for (Iterator<T> it = animals.iterator(); it.hasNext();) {
            T a = it.next();
            if (a.getName().equalsIgnoreCase(name)) {
                it.remove();
                return;
            }
        }
        throw new Errors.AnimalNotFound("Animal '" + name + "' not found");
    }

    public List<T> getAnimals() {
        return animals;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentSize() {
        return animals.size();
    }
    
    @Override
    public String toString() {
        return "Cage{" +
                label + "=" + animals +
                ", capacity=" + capacity +
                ", free=" + (capacity - getCurrentSize()) +
                '}';
    }
}
