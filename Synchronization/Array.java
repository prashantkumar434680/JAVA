class Q{
    int arr[][];
    int count = 5;
    Q(){
     arr = new int[5][];
     for(int i=0;i<5;i++){
        if(i%2 == 0)
        arr[i]=new int[3];

        else 
        arr[i] = new int[5];
    }
   }

    void set(){
       for(int i=0;i<5;i++){
          for(int j=0;j<arr[i].length;j++){
            arr[i][j] = count;
            count++;
          }
       }
    }

    void display(){
        for(int i=0;i<5;i++){
            for(int j=0;j<arr[i].length;j++){
              System.out.print(arr[i][j]+" ");
            }
            System.out.println();
         }
    }

}

public class Array {
    public static void main(String[] args) {
        Q ob = new Q();
        ob.set();
        ob.display();
    }
}
