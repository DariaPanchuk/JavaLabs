package cages;

public class Errors {
    public static class CageFull extends Exception {
        public CageFull(String message) {
            super(message);
        }
    }

    public static class AnimalNotFound extends Exception {
        public AnimalNotFound(String message) {
            super(message);
        }
    }
}
