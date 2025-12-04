class MyThreadOne extends Thread {
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName() + " - " + i);
            Thread.yield();
        }
    }
}
public class MainSleep {
    public static void main(String[] args) throws InterruptedException {
        MyThreadOne t1 = new MyThreadOne();
        MyThreadOne t2 = new MyThreadOne();
        t1.sleep(5000);
        t1.start();
        t2.start();
        t1.sleep(5000);
        // t1.join();
        // t2.join();
    }
}
