import java.util.Scanner;
abstract class Store {
   abstract void addCustomer(String name , double Contact_num, String membership);
   abstract void payCard();
   abstract void showDetails();
   abstract void deposit();
}

class Detail extends Store {
   String name;
   double Contact_num;
   String membership;
   double balance;
   int amount;
   
   public void addCustomer(String name , double Contact_num, String membership)
   {
      this.name = name;
	  this.Contact_num = Contact_num;
	  this.membership = membership;
	  
	  System.out.println("Name: "+name+" \nContact_num: "+Contact_num+" Membership: "+membership);
   }
   
   public void payCard(){
    int choice=0;
	System.out.println("Choose Payment Method...");
	System.out.println("1:DebitCard");
	System.out.println("2:CreditCard");
	
	Scanner sc = new Scanner(System.in);
	choice = sc.nextInt();
    
    switch(choice){
     case 1:
	 payment_Method("DebitCard");
	 break;
	 
	 case 2:
	 payment_Method("CreditCard");
	 break;
    }	
   }
   
   public void payment_Method(String card){
    System.out.println("your payment processed through"+card+"please wait...");
   }
   
   public void deposit(){
    System.out.println("Enter the amount you want to deposit:");
	Scanner balanc = new Scanner(System.in);
	int num = balanc.nextInt();
	payCard();
	amount+=num;
	
	System.out.println("Your amount Deposited successfully.");
	System.out.println("Total avliable balance is: "+amount);
   }
   
   void showDetails(){
     System.out.println("Name: "+name+" \nContact_num: "+Contact_num+" Membership: "+membership);
   }
}
class Main_Store{
 public static void main(String arg[]){
   Detail d = new Detail();
d.addCustomer("Prashant",7850094,"Regular");
d.deposit();   
 }
}