import java.util.*;
public class Validator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter phone number");
        String phone = sc.nextLine();

        System.out.println("Enter the IP Address");
        String Ip = sc.nextLine();

        boolean validPhone = phone.matches("^[0-9]{10}$");
        boolean validIp = Ip.matches("^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$");

        System.out.println("Phone number valid: " + validPhone);
        System.out.println("IP address valid: " + validIp);
    }
}
