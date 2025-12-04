import java.util.Random;

class Search implements Runnable { 
    private final int start;
    private final int end;
    private final int target;
    private final int[] arr;
    private long timeTaken;
    private boolean found = false;

    public Search(int[] arr, int start, int end, int target) {
        this.start = start;
        this.end = end;
        this.target = target;
        this.arr = arr;
    }

 
    public void run() {
        long startTime = System.currentTimeMillis();

        for (int i = start; i < end; i++) {
            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        timeTaken = System.currentTimeMillis() - startTime;
        System.out.println(Thread.currentThread().getName() + "  Time taken: " + timeTaken + "ms  Found: " + found);
    }

    public boolean isFound() {
        return found;
    }
}

public class Array {
    public static void main(String[] args) throws InterruptedException {  // Fixed: Added throws
        int totalThread = 4;
        int target = 40;
        int size = 100_000_000; 
        int[] arr = new int[size];
        Random random = new Random();

        // Fill array with random numbers
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(1000); 
        }

        Thread[] threads = new Thread[totalThread];
        Search[] tasks = new Search[totalThread];
        
        
        int chunkSize = size / totalThread;
        for (int i = 0; i < totalThread; i++) {
            int start = i * chunkSize;
            int end = (i == totalThread - 1) ? size : start + chunkSize;
            tasks[i] = new Search(arr, start, end, target);
            threads[i] = new Thread(tasks[i], "Thread-" + (i + 1));
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        boolean found = false;
        for (Search task : tasks) {
            if (task.isFound()) {
                found = true;
                break;
            }
        }
        System.out.println("\nElement " + target + " found: " + found);  // Fixed: Moved outside loop
    }
}