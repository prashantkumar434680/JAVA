class MyThread extends Thread{
    public void run(){
        for(int i=0;i<5;i++)
        System.out.println(i);
    }
}
public class TwoThread {
    public static void main(String[] args) throws Exception{
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.sleep(5000);
        t1.start();
        t2.start();
        t2.sleep(1000);

        t1.join();
        t2.join();
    }
}
