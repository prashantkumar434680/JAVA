class Stack{
   int data[];
   int top;
   int size;
   Stack(int s){
   data = new int[s];
   top = -1;
   size =s;
   }
   
   void push(int d){
   if(top == size-1)
   {
   System.out.println("Stack is full.");
   return;
   }
   
   data[++top] = d;
   System.out.println(d);
   }
   
   void pop(){
   if(top == -1){
   System.out.println("Stack is empty");
   return;
   }
   int val = data[top];
   top--;
   System.out.println(val);
   }
}

class TestStack{
   public static void main(String args[]){
   Stack s1 = new Stack(15);
   
System.out.println("These element's are pushed");   
for(int i=0;i<20;i++){
   s1.push(i); 
}   

System.out.println("These element's are popped");
for(int i=0;i<20;i++){
   s1.pop(); 
}  
}   
}