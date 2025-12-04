class MyThread extends Thread{
    public void run(){
        System.out.println("This is MyThread class Object");
    }
}
public class Main {
    public static void main(String args[]){
     MyThread ob = new MyThread();
     ob.run();
    }
}
