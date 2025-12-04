class MyThread extends Thread {
    public void run(){
        System.out.println("Thread running by extending Thread class");
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();//start the thread
    }
}