class MyThread extends Thread {
    public void run(){
        System.out.println("This is the mythread class");
    }
}

class TestRunnable implements Runnable{
    public void run(){
        System.out.println("This is the TestRunnable class");
    }
}
public class Main {
    public static void main(String[] args)throws InterruptedException {
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(new TestRunnable());
        t1.start();  // start t1 
        t2.start();   // start t2

        t1.join(); // wait for t1 executuion
        t2.join(); // wait for t2 executuion
    }
}
