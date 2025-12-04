class Stack{
    int arr[];
    int size;
    int cp;

    public Stack(int size) {
        this.size = size;
        arr = new int[size];
        cp = -1;
    }

    public boolean Isempty(){
        return cp == -1;
    }

    public boolean IsFull(){
        return cp == size -1;
    }

    public int pop(){
        if(Isempty())
        return -1;
        int e = arr[cp];
        cp--;
        return e;
    }

    public void push(int x){
        if(IsFull()){
            System.out.println("array is full");
        }
    }
    
}
public class Stack {
   public static void main(String[] args) {
       
   }    
}
