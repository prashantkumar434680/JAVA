abstract class Figure {
    double dim1;
	double dim2;
	
	Figure(double dim1,double dim2){
	this.dim1 = dim1;
    this.dim2 = dim2;	
	}
	
	abstract double area();
}

class Rectangle extends Figure{
    Rectangle(double dim1,double dim2)
	{
	super(dim1,dim2);
	}
	
	double area(){
	System.out.println("Inside area rectangle.");
	return dim1*dim2;
	}
}

class Trangle extends Figure{
    Trangle(double dim1,double dim2){
    super(dim1,dim2); 
    }	
	
	double area(){
	System.out.println("Inside area Trangle.");
	return dim1*dim2;
	}
}

class Findarea{
  public static void main(String args[]){
   //Figure f = new Figure(10,20); //illegal now
   Rectangle r = new Rectangle(10,20);
   Trangle t = new Trangle(10,20);
   Figure figure+; //this is ok,no object is created
   
   figure = r;
   System.out.println("Area is " + figure.area());
   
   figure = t;
   System.out.println("Area is " + figure.area());
  }
}