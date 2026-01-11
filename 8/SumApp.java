import java.util.Random;
import java.util.concurrent.*;

public class SumApp {
    private static final int ARRAY_SIZE = 1_000_000;
    private static final int THRESHOLD = 20;

    static class SumTask extends RecursiveTask<Long> {
        private final int[] array;
        private final int start;
        private final int end;

        public SumTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            if ((end - start) < THRESHOLD) {
                long sum = 0;
                for (int i = start; i < end; i++) {
                    sum += array[i];
                }
                return sum;
            } else {
                int mid = start + (end - start) / 2;

                SumTask leftTask = new SumTask(array, start, mid);
                SumTask rightTask = new SumTask(array, mid, end);

                leftTask.fork();
                long rightResult = rightTask.compute();
                long leftResult = leftTask.join();

                return leftResult + rightResult;
            }
        }
    }

    public static void main(String[] args) {
        int[] array = new int[ARRAY_SIZE];
        Random random = new Random();

        System.out.println("Generation of array (" + ARRAY_SIZE + " elements)...");
        long checkSum = 0;
        for (int i = 0; i < ARRAY_SIZE; i++) {
            array[i] = random.nextInt(101);
            checkSum += array[i];
        }
        System.out.println("Array is ready.");

        try (ForkJoinPool pool = new ForkJoinPool()) {

            System.out.println("Starting computation...");
            long startTime = System.currentTimeMillis();

            SumTask mainTask = new SumTask(array, 0, ARRAY_SIZE);
            long result = pool.invoke(mainTask);

            long endTime = System.currentTimeMillis();

            System.out.println("Results: " + result);
            System.out.println("Time: " + (endTime - startTime) + " мс");
            System.out.println("Check sum: " + checkSum);
            System.out.println("Matches: " + (result == checkSum));
        }
    }
}