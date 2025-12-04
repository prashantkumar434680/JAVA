import java.util.*;

class Search implements Runnable {
    private int start;
    private int end;
    private int arr[];
    private int target;
    private long timeTaken;
    private volatile boolean found;  // Made volatile for visibility

    public Search(int arr[], int start, int end, int target) {
        this.arr = arr;
        this.start = start;
        this.end = end;
        this.target = target;
        this.found = false;
    }

    public void run() {
        long Start_Time = System.currentTimeMillis();
        for (int i = start; i < end; i++) {
            if (arr[i] == target) {
                found = true;
                break;
            }
        }
        long Timetaken = System.currentTimeMillis() - Start_Time;
        System.out.println("Thread " + Thread.currentThread().getId() + " takes time " + Timetaken);
    }

    public boolean IsFound() {
        return found;
    }
}

public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array");
        int size = sc.nextInt();

        System.out.println("Enter the no of threads");
        int num_threads = sc.nextInt();

        System.out.println("Enter the target element");
        int target = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter the elements of array");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        Thread[] threads = new Thread[num_threads];
        Search[] tasks = new Search[num_threads];

        int chunk_Size = size / num_threads;

        for (int i = 0; i < num_threads; i++) {  // Changed from size to num_threads
            int start = i * chunk_Size;
            int end = (i == num_threads - 1) ? size : start + chunk_Size;
            tasks[i] = new Search(arr, start, end, target);
            threads[i] = new Thread(tasks[i]);
            threads[i].start();  // Start the thread immediately
        }

        // Wait for all threads to complete
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Check results after all threads complete
        boolean found = false;
        for (Search s : tasks) {
            if (s.IsFound()) {
                found = true;
                break;
            }
        }
        System.out.println("Element " + target + " found: " + found);
    }
}