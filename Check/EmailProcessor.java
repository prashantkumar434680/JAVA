import java.util.Scanner;

public class EmailProcessor {
    public static void main(String args[]){
       Scanner scanner = new Scanner(System.in);
       String email = scanner.nextLine();

       String userName = email.substring(0,email.indexOf('@'));
       System.out.println("Username is: "+userName);

       String domain = email.substring(email.indexOf('@')+1);
       if(domain.equals("gmail.com"))
       System.out.println("Domain is gmail.com");
       else
       System.out.println("Domain is not gmail.com");
    }
}
