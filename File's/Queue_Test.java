class Complexnumber {
    private double img;
    private double real;

    Complexnumber(double real, double img) {
        this.img = img;
        this.real = real;
    }

    public String toString() {
        return real + " + " + img + "i";
    }
}

class Queue {
    private Complexnumber[] arr;
    private int size;
    private int front, rear;

    Queue(int s) {
        this.size = s;
        this.front = -1;
        this.rear = -1;
        this.arr = new Complexnumber[size];
    }

    private boolean isempty() {
        return front == -1;
    }

    private boolean isfull() {
        return rear == size - 1;
    }

    void Enqueue(Complexnumber C) {
        if (isfull()) {
            System.out.println("Queue is Full.");
            return;
        }
        if (isempty()) {
            front = 0; // Initialize front when first element is added
        }
        arr[++rear] = C;
        System.out.println("Element added to queue: " + C);
    }

    Complexnumber Dequeue() {
        if (isempty()) {
            System.out.println("Queue is Empty.");
            return null;
        }
        Complexnumber element = arr[front];
        if (front >= rear) { // If only one element was in the queue
            front = -1;
            rear = -1;
        } else {
            front++;
        }
        return element;
    }
}

class Queue_Test {
    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.Enqueue(new Complexnumber(1, 2));
        q.Enqueue(new Complexnumber(3, 4));
        q.Enqueue(new Complexnumber(5, 6));

        System.out.println("Front element is Dequeue: " + q.Dequeue());

        System.out.println("Dequeued element: " + q.Dequeue());

        q.Dequeue(); // This will print "Queue is Empty."
    }
}
