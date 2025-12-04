import java.util.Scanner;
class Validator{
  void checkNumber(String number) {
    if (number.startsWith("6") || number.startsWith("7") || number.startsWith("8") || number.startsWith("9")) {
        if (number.length() == 10) {
            for (int i = 0; i < number.length(); i++) {
                if (!Character.isDigit(number.charAt(i))) {
                    System.out.println("You entered a wrong number (contains non-digit characters).");
                    return;
                }
            }
            System.out.println("This is a correct number.");
        } else {
            System.out.println("You entered a wrong number (incorrect length).");
        }
    } else {
        System.out.println("You entered a wrong number (does not start with 6, 7, 8, or 9).");
    }
}
  void checkIP(String ipaddress){
    if(ipaddress.length() == 15){
	   String[] octets = ipaddress.split("\\.");
	   if(octets.length == 4){
	     for(String octet : octets){
		    if(octet.length() != 3){
			 System.out.println("Invalid IP: Each octet must be 3 digits.");
			 return;
			}
			else{
			  int value = Integer.parseInt(octet);
			  if(value < 0 || value > 255){
			    System.out.println("Invalid IP: Octet " + octet + " out of range (0-255).");
				return;
			  }
			}
		 }

		System.out.println("You Enter valid IP Address.");  

	    }
		else {
		  System.out.println("Invalid IP: Must have 4 octets se_____parated by dots.");
		}
	}
	else{
	  System.out.println("Invalid IP: Length must be 15 characters.");
	}
  }
  public static void main(String args[]){
   Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your mobile Number...");
        String number = scanner.nextLine();

        Validator n1 = new Validator();
        n1.checkNumber(number);

        System.out.println("Enter your IP Address...");
        String ipaddress = scanner.nextLine();
        n1.checkIP(ipaddress);

        scanner.close();
  }
}