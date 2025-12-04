class ProducerAndConsumer {
    int[] buffer;
    int in = 0, out = 0, count = 0, buffer_size;

    public ProducerAndConsumer(int buffer_size) {
        this.buffer_size = buffer_size;
        this.buffer = new int[buffer_size];
    }

    // Producer method
    public synchronized void produce() throws InterruptedException {
        for (int i = 0; i < 100; i++) {
            while (count == buffer_size) {
                System.out.println("Buffer is full. Producer waiting...");
                wait();
            }

            int item = (int)(Math.random() * 100);
            buffer[in] = item;
            in = (in + 1) % buffer_size;
            count++;
            System.out.println("Produced: " + item);

            notify();  // Wake up consumer
            Thread.sleep(100); // Slow down for demo
        }
    }

    // Consumer method
    public synchronized void consume() throws InterruptedException {
        for (int i = 0; i < 100; i++) {
            while (count == 0) {
                System.out.println("Buffer is empty. Consumer waiting...");
                wait();
            }

            int item = buffer[out];
            out = (out + 1) % buffer_size;
            count--;
            System.out.println("Consumed: " + item);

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

public class Buffer {
    public static void main(String[] args) {
        ProducerAndConsumer ob = new ProducerAndConsumer(10);
        Producer t1 = new Producer(ob);
        Consumer t2 = new Consumer(ob);
        
        t1.start();
        t2.start();
    }
}
