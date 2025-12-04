class Stack {
    int arr[];
    int cp;
    int size;
    Stack(int s)
    {
        size = s;
        arr = new int[s];
        cp = -1;
    }

    private boolean isempty(){
        return cp == -1;
    }

    private boolean isfull(){
        return cp == size - 1;
    }

    int peek(){
        if(isempty()){
        System.out.println("Stack is empty.\n");
        return 0;
        }

        return arr[cp];
    }

    void push(int d)
    {
        if(isfull()){
            System.out.println("Stack is Full.\n");
            return;
        }

        arr[++cp] = d;
        System.out.println(d + " is pushed in Stack\n");
    }

    int pop(){
        if(isempty())
        {
        System.out.println("Stack is empty.\n");
        return 0;
        }

        return arr[cp--];
    }
}

class Test_Stack {
    public static void main(String[] args) {
        Stack s1 = new Stack(5);
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.push(50);
        s1.push(60);

        System.out.println("Top element is: " + s1.peek());

        System.out.println("pop element is: " + s1.pop());
    }
}





// class stack {
//     int[] arr;
//     int cp;
//     int size;

//     // Constructor to initialize stack
//     stack(int size) {
//         this.size = size;
//         arr = new int[size];
//         cp = -1;
//     }

//     // Method to check if the stack is empty
//     private boolean isempty() {
//         return cp == -1;
//     }

//     // Method to check if the stack is full
//     private boolean isfull() {
//         return cp == size - 1;
//     }

//     // Method to peek at the top element of the stack
//     int peek() {
//         if (isempty()) {
//             System.out.println("Stack is empty.\n");
//             return 0;
//         }

//         return arr[cp];
//     }

//     // Method to push an element onto the stack
//     void push(int d) {
//         if (isfull()) {
//             System.out.println("Stack is Full.\n");
//             return;
//         }

//         arr[++cp] = d;
//         System.out.println(d + " is pushed in Stack\n");
//     }

//     // Method to pop an element from the stack
//     int pop() {
//         if (isempty()) {
//             System.out.println("Stack is empty.\n");
//             return 0; 
//         }

//         return arr[cp--];
//     }
// }
// class Test_Stack {
//     public static void main(String[] args) {
//         stack s1 = new stack(5);
//         s1.push(10);
//         s1.push(20);
//         s1.push(30);
//         s1.push(40);
//         s1.push(50);
//         s1.push(60); 

//         System.out.println("Top element is: " + s1.peek());

//         s1.pop();
//         System.out.println("Top element after pop is: " + s1.peek());


//         s1.pop(); 
//     }
// }
