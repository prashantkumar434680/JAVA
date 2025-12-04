class Person {
  String name;
  int Age;
  String address;
  
  void SetValues(String name, int Age, String address){
    this.name = name;
	this.Age = Age;
	this.address = address;
  }
  
  void show(){
    System.out.println("Name: "+this.name);
	System.out.println("Age: "+this.Age);
	System.out.println("Address: "+this.address);
  }
}

class Student extends Person {
    String Branch;
	int sem;
	
	void SetValues(String name, int Age, String address,String Branch, int sem){
	  super.SetValues(name,Age,address);
	  this.Branch = Branch;
	  this.sem = sem;
	}
	
	void show(){
	  super.show();
	  System.out.println("Branch: "+this.Branch);
	  System.out.println("Sem: "+this.sem);
	}
}

class Employee extends Person{
    String Organization;
    String designation;
    int salary;

    void SetValues(String name, int Age, String address,String Organization,String designation,int salary){
	   super.SetValues(name, Age,address);
	   this.Organization = Organization;
	   this.designation = designation;
	   this.salary = salary;
	}
	
	void show(){
	  super.show();
	  System.out.println("Organization: "+this.Organization);
	  System.out.println("Designation: "+this.designation);
	  System.out.println("Salary: "+this.salary); 
	}
}

class Test_Person {
    public static void main(String args[]){
	   System.out.println("Person details is: ");
       Person p1 = new Person();
       Person p2 = new Person();
       p1.SetValues("Prashant",20,"Alwar");
       p2.SetValues("Rahul",22,"Jaipur");
       p1.show();
       p2.show();
	   
	   System.out.println("\n\nStudent details is: ");
       Student s1 = new Student();
       Student s2 = new Student();
       s1.SetValues("Balram", 22, "jaipur", "cse", 3);
       s2.SetValues("Ajay", 23, "Banswara", "ece", 3);
       s1.show();
       s2.show();
       System.out.println("\n\nEmployee details is: ");
       Employee e1 = new Employee();
       Employee e2 = new Employee();
       e1.SetValues("Prashant", 20, "Alwar", "Google","Manager",2023000000);
       e2.SetValues("Balram", 22, "Jaipur", "Amazon","Manager",2000005000);
       e1.show();
       e2.show();
 
	}
}