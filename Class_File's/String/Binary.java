import java.util.Scanner;
class Binary{
   void check(String str){
    if(str.matches("[01]+")){
	  System.out.println("This is an Binary Sequence.");
	}
	else {
	  System.out.println("This is not a Binary Sequence.");
	}
   }
   public static void main(String args[]){
     Scanner scanner = new Scanner(System.in);
	
     System.out.println("Enter the input here.");
     String input = scanner.nextLine();
     Binary b1 = new Binary();	
	 b1.check(input);
   }
}