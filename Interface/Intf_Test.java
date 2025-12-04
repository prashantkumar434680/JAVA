interface Instack{
    void push(int data);
    int pop();
}

class Fixedstack implements Instack{
    private int stack[];
    private int tos;

    // allocate and initilize stack
    public Fixedstack(int size) {
     stack = new int[size];
     tos= -1;
    }
    
    // push an item onto the stack
    public void push(int data)
    {
        if(tos==stack.length-1)
        {
            System.out.println("Stack is full.");
            return;
        }

        else 
          stack[++tos] = data;

    }

    public int pop(){
        if(tos==-1)
        {
            System.out.println("Stack is underflow.");
            return 0;
        }
        else 
        {
            int x = stack[tos--];
            return x;
        }
        
    }
}
class Intf_Test {
    public static void main(String[] args) {
        Fixedstack s1 = new Fixedstack(5);
        Fixedstack s2 = new Fixedstack(5);
        System.out.println("push in stack 1...");
        for(int i=0;i<7;i++){
            s1.push(i);
        }
        System.out.println("push in stack 2...");
        for(int i=6;i<12;i++){
            s2.push(i);
        }
        System.out.println("pop from stack 1...");
        for(int i=0;i<6;i++){
            System.out.println(s1.pop());
        }

        System.out.println("pop from stack 2...");
        for(int i=0;i<6;i++){
            System.out.println(s2.pop());
        }
    }
}