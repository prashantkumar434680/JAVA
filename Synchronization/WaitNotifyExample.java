class SharedResource {
    boolean isReady = false;

    synchronized void waitForSignal() throws Exception{
        while(!isReady){
            System.out.println(Thread.currentThread().getName()+" waiting...");
            wait();
        }
        System.out.println(Thread.currentThread().getName()+" got the signal!");
    }

    synchronized void sendSignal(){
        isReady = true;
        System.out.println("Signal sent");
        notify();
    }
}


public class WaitNotifyExample {
    public static void main(String[] args) {
        SharedResource r1 = new SharedResource();
        // Consumer
        new Thread(()->{
            try {
                r1.waitForSignal();
            } catch (Exception e) {
                System.out.println("Error is: "+e);
            }
        },"Thread-1").start();

        // Producer

        new Thread(()->{
            try {
                r1.sendSignal();
            } catch (Exception e) {
                System.out.println("Error is: "+e);
            }
        },"Thread-2").start();
    }
}
