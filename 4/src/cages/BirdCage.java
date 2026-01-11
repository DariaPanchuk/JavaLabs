package cages;

import animals.Bird;

public class BirdCage extends Cage<Bird> {
    public BirdCage(int capacity) {
        super(capacity, "birds");
    }
}
