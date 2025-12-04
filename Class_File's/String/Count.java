import java.util.Scanner;

class Count{

   void c_word(String str){
    int count = 0;
	str = str.trim();
	for (String c: str.split("\\s+"))
	count++;
	
	System.out.println("number of words is: "+count);
   }   
   public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);
	
	System.out.println("Enter the input here.");
	String input = scanner.nextLine();
	
	Count c = new Count();
	c.c_word(input);
   }
}