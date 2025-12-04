import java.util.Scanner;
class Email {

  void check(String[] emails){
	for(String email:emails){
    if(email.length() == 0){
	 System.out.println("Email length is 0.");
	 return;
    } 
    else{
	 char firstchar = email.charAt(0);
	 if(Character.isUpperCase(firstchar)){
	  System.out.println(email);
	 }
	} 	
	 }
  }
  public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of Array:");
        int size = scanner.nextInt();
        String[] arr = new String[size];
        scanner.nextLine();
        System.out.println("Enter " + size + " Emails...");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextLine();
        }
  
       System.out.println("Emails whose starts from Uppercase letter...");
       Email emailObj = new Email();
        emailObj.check(arr); 
        scanner.close();
  }
}