public class SleepExample {
    public static void main(String[] args) {
        Runnable task = () -> {
            try {
                String name = Thread.currentThread().getName();
                System.out.println(name+" is going to sleep");
                Thread.sleep(2000); // slepp for two seconds
                System.out.println(name+" wokeup.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };
        Thread t = new Thread(task);
        t.start();
    }
}
