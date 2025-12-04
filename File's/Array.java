class Array {
  public static void main(String args[]){
   int [][]arr;
   arr = new int[6][];

   for(int i=0;i<6;i++){
     if(i % 2 == 0){
	 arr[i] = new int[3];
	 }
	 else {
	 arr[i] = new int[4];
	 }
	} 
	int num = 5;
	for(int i =0;i<6;i++){
	   for(int j = 0;j<arr[i].length;j++){
	   arr[i][j] = num;
	   num++;
	   }
	}  
for(int i =0;i<6;i++){
    for(int j=0;j<arr[i].length;j++){
	 System.out.print(arr[i][j] + " ");
	}
	System.out.println();
}	
  }
}