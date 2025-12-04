
import java.io.IOException;

class MyRunnable implements Runnable{
    public void run(){
        System.out.println("This is MyRunnable Methods");
    }
}
class MyThreads extends Thread{
    public void run(){
        System.out.println("This is Thread Method");
    }
}
public class Run {
    public static void main(String[] args) throws Exception{
        Thread t1 = new Thread(new MyRunnable());
        MyThreads t2 = new MyThreads();
        t1.start();
        t2.start();
        // t1.run();
        // t2.run();
        t1.join();
        t2.join();
    }
}
