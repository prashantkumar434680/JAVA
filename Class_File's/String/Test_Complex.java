class Complex {
  int img;
  int real;
  
  Complex(){
   // This is the default constructor
  }
  
  Complex(int real ,int img){
      this.real = real;
	  this.img = img;
  }
  
  void show(){
       this.real = real;
       System.out.println(real + "+" + img + "i"); 	   
  }
  
  Complex Addition(int real1,int real2,int img1,int img2){
       int Real = real1+real2;
	   int Img = img1+img2;
	   
	   return new Complex(Real,Img);
  }
  
  Complex Addition(Complex c1, Complex c2){
       int Real = c1.real + c2.real;
	   int Img = c1.img+c2.img;
	   
	   return new Complex(Real,img);
  }
  
    Complex Addition(Complex c1){
       int Real = real + c1.real;
	   int Img = img+c1.img;
	   
	   return new Complex(Real,img);
  }
}

 class Test_Complex{
 public static void main(String args[])
 {
 Complex c1 = new Complex();
 Complex c2 = new Complex();
 Complex result1 = c1.Addition(10, 20, 30, 40);
 System.out.print("Result of addition (real & imaginary parts): ");
 result1.show();
 Complex c3 = new Complex(10,20);
 Complex c4 = new Complex(90,50);
 Complex result2 = c3.Addition(c4);
 System.out.print("Result of addition (one Complex object with calling object): ");
 result2.show();
 Complex c5 = new Complex(1,5);
 Complex c6 = new Complex(5,9);
 Complex result3 = c5.Addition(c5, c6);
 System.out.print("Result of addition (two Complex objects): ");
 result3.show();
 }
 }