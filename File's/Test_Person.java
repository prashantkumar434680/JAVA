
class Person {
    String name;
    int age;
    String address;

    void SetValues(String name,int age,String address)
    {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    void show(){
        System.out.println("Name is: " + name);
        System.out.println("Age is: " + age);
        System.out.println("Addess is: " + address);
    }
}

class Student extends Person {
    String branch;
    int semester;
    
    void SetValues(String name,int age,String address,String branch,int semester){
    super.SetValues(name, age, address);
    this.branch = branch;
    this.semester = semester;
    }

    void show(){
        super.show();
        System.out.println("Branch is: " + branch);
        System.out.println("Branch is: " + semester);
    }
}

class Employee extends Person {
    String Organization;
    String designation;
    int Salary;

    void SetValues(String name,int age,String address,String Organization,String designation,int Salary){
        super.SetValues(name, age, address);
        this.Organization = Organization;
        this.designation = designation;
        this.Salary = Salary;
    }

    void show(){
        super.show();
        System.out.println("Organization is: " + Organization);
        System.out.println("designation is: " + designation);
        System.out.println("Salary is: " + Salary);
    }
}
class Test_Person {
    public static void main(String[] args) {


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