import java.util.Scanner;
class Domain{
   void check(String Dname){
      boolean v1 = Dname.startsWith("gmail");
	  if(v1 == true){
	   System.out.println("This is True");
	  }
	  else {
	   System.out.println("This is False");
	  }
   }
   public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);
	
	System.out.println("Enter the input(gmail.com)");
	String Dname = scanner.nextLine();
	
	Domain d1 = new Domain();
	d1.check(Dname);
   }
}