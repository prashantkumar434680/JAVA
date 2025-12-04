import java.util.*;
public class Upper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of emails: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Enter email addresses:");
        for (int i = 0; i < n; i++) {
            String email = sc.nextLine();
            if (Character.isUpperCase(email.charAt(0))) {
                System.out.println(email);
            }
        }
    }
}
