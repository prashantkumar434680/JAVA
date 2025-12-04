class Priority implements Runnable {
    public void run(){
        System.out.println(Thread.currentThread().getName()+" Priority: "+Thread.currentThread().getPriority());
    }
}
public class TestMain {
    public static void main(String[] args) {
        Priority task = new Priority();  

        Thread t1 = new Thread();
        Thread t2 = new Thread();
        Thread t3 = new Thread();

        t1.setPriority(Thread.MIN_PRIORITY);   
        t2.setPriority(Thread.NORM_PRIORITY);   
        t3.setPriority(Thread.MAX_PRIORITY);     

        t3.setName("High-Priority-Thread");

        t1.start();
        t2.start();
        t3.start();

        System.out.println( "Main Thread Priority: " + Thread.currentThread().getPriority());
    }
}
