class Student {
	static int ece =0;
	static int cse =0;
	static int bme =0;
    String name;
	String branch;
	int age;
	String enrollment;
	Student(String name,String branch,int age){
	  this.name = name;
	  this.age = age;
	  this.branch = branch;
	}
	
	void generateenroollment(Student s){
		String e;
	   if(s.branch.equals("CSE")){S
		   cse++;
	      if(cse < 10){
		   e = "CSE0"+cse;
		   s.enrollment = e;
		  }
		  else{
		   e = "CSE"+cse;
		   s.enrollment = e;
		  }
	   }
	   
	   if(s.branch.equals("ECE")){
		   ece++;
	      if(ece < 10){
		   e = "ECE0"+ece;
		   s.enrollment = e;
		  }
		  else{
		   e = "ECE"+ece;
		   s.enrollment = e;
		  }
	   }
	  
	   if(s.branch.equals("BME")){
		   bme++;
	      if(bme < 10){
		   e = "BME0"+bme;
		   s.enrollment = e;
		  }
		  else{
		   e = "BME"+bme;
		   s.enrollment = e;
		  }
	   }
	   
	   //System.out.println("Enrollment : " + s.enrollment);
	}
	void display()
	{
		System.out.println("Enrollment : " + enrollment);
	}
}

class Main1_Test{
  public static void main(String args[]){
    Student s1 = new Student("Mohit","CSE",20);
	s1.generateenroollment(s1);
	s1.display();
	
	 Student s2 = new Student("Mohit","CSE",20);
	 s2.generateenroollment(s2);
	 s2.display();
	
	 Student s3 = new Student("Mohit","CSE",20);
	 s3.generateenroollment(s3);
	 s3.display();
	
	 Student s4 = new Student("Mohit","ECE",20);
	 s4.generateenroollment(s4);
	 s4.display();
	
	 Student s5 = new Student("Mohit","ECE",20);
	 s5.generateenroollment(s5);
	 s5.display();
	 
	 Student s6 = new Student("Mohit","ECE",20);
	 s6.generateenroollment(s6);
	 s6.display();
	
	 Student s7 = new Student("Mohit","ECE",20);
	 s7.generateenroollment(s7);
	 s7.display();
	
	 Student s8 = new Student("Mohit","ECE",20);
	 s8.generateenroollment(s8);
	 s8.display();
	
	 Student s9 = new Student("Mohit","BME",20);
	 s9.generateenroollment(s9);
	 s9.display();
	 
	 Student s10 = new Student("Mohit","BME",20);
	 s10.generateenroollment(s10);
	 s10.display();
	
	 Student s11 = new Student("Mohit","BME",20);
	 s11.generateenroollment(s11);
	 s11.display();
	
	 Student s12 = new Student("Mohit","BME",20);
	 s12.generateenroollment(s12);
	 s12.display();
	
	 Student s13 = new Student("Mohit","CSE",20);
	 s13.generateenroollment(s13);
	 s13.display();
  }

}