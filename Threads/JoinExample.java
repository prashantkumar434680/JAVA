public class JoinExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() ->{
            System.out.println("Thread 1 started");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            System.out.println("Thread 1 completed");  
        });


        Thread t2 = new Thread(() ->{
            System.out.println("Thread 1 started");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            System.out.println("Thread 1 completed");  
        });

        t1.start();
        t2.start();

        t1.join(); // Main thread waits for t1 to complete
        t2.join(); // Main thread waits for t2 to complete

        System.out.println("Both threads completed");
    }
}
