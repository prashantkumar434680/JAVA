import java.util.Scanner;

public class gmail {
    public static void main(String args[]){
      Scanner scanner = new Scanner(System.in);
      System.out.println("Enter the email");
      String email = scanner.nextLine();

      String UserName = email.substring(0,email.indexOf('@'));
      String LastName = email.substring(email.indexOf('@')+1);

      System.out.println("UserName is: "+UserName);
      if(LastName.startsWith("gmail")){
        System.out.println("This is start with Gmail");
      }
      else{
        System.out.println("This is not start with Gmail");
      }
    }
}
