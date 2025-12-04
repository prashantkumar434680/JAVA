class ProducerAndConsumer {
    boolean flag;
    int count;

    public ProducerAndConsumer() {
        this.flag = false;
        count = 0;
    }

    // Producer method
    public synchronized void produce() throws InterruptedException {
        for (int i = 0; i < 100; i++) {
            while (flag == true) {
                System.out.println("Buffer is full. Producer waiting...");
                wait();
            }

            int item = (int)(Math.random() * 100);
            count = item;
            System.out.println("Produced: " + count);
            flag = true;

            notify();  // Wake up consumer
            Thread.sleep(100); // Slow down for demo
        }
    }

    // Consumer method
    public synchronized void consume() throws InterruptedException {
        for (int i = 0; i < 100; i++) {
            while (flag == false) {
                System.out.println("Buffer is empty. Consumer waiting...");
                wait();
            }

            int item = count;
            System.out.println("Consumed: " + item);
            flag = false;

            notify();  // Wake up producer
            Thread.sleep(150); // Slow down for demo
        }
    }
}

class Producer extends Thread{
    ProducerAndConsumer pc;

    public Producer(ProducerAndConsumer pc) {
        this.pc = pc;
    }
    
    public void run(){
        try {
            pc.produce();
        } catch (Exception e) {
            System.out.println("Error is: "+e);
        }
    }
}

class Consumer extends Thread{
    ProducerAndConsumer pc;

    public Consumer(ProducerAndConsumer pc) {
        this.pc = pc;
    }

    public void run(){
        try {
            pc.consume();
        } catch (Exception e) {
            System.out.println("Error is: "+e);
        }
    }
    
}

public class PC {
    public static void main(String[] args) {
        ProducerAndConsumer ob = new ProducerAndConsumer();
        Producer t1 = new Producer(ob);
        Consumer t2 = new Consumer(ob);
        
        t1.start();
        t2.start();
    }
}
