class Stack {
    int[] arr;
    int top = -1;
    int size;

    public Stack(int size) {
        this.size = size;
        arr = new int[size];
    }

    // synchronized push method
    public synchronized void push(int value) throws InterruptedException {
        while (top == size - 1) {
            wait(); // wait if stack is full
        }

        arr[++top] = value;
        System.out.println("Produced: " + value);

        // if stack becomes full, notify all waiting threads (especially consumer)
        if (top == size - 1) {
            notifyAll();
        }
    }

    // synchronized method to pop all elements
    public synchronized void popAll() throws InterruptedException {
        // wait until stack is full
        while (top < size - 1) {
            wait();
        }

        System.out.println("\nStack is full. Consuming all elements:");
        while (top >= 0) {
            System.out.println("Consumed: " + arr[top--]);
        }

        // notify producers if they are waiting after full stack
        notifyAll();
    }
}

class Producer extends Thread {
    Stack stack;
    int value;

    public Producer(Stack stack, int value) {
        this.stack = stack;
        this.value = value;
    }

    public void run() {
        try {
            stack.push(value);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Consumer extends Thread {
    Stack stack;

    public Consumer(Stack stack) {
        this.stack = stack;
    }

    public void run() {
        try {
            stack.popAll(); // consumes all when stack is full
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Test_Stack {
    public static void main(String[] args) {
        Stack stack = new Stack(5);

        // Create and start producer threads
        for (int i = 1; i <= 5; i++) {
            new Producer(stack, i * 10).start();
        }

        // Create and start one consumer thread
        new Consumer(stack).start();
    }
}
