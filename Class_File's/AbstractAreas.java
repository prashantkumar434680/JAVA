abstract class Figure {
    double dim1;
    double dim2;
    Figure(double a,double b) {
     dim1 = a;
     dim2 = b;
    }
  
    abstract double area();
}

class Rectangle extends Figure{
    Rectangle(double a,double b)
    {
      super(a,b);
    }

    double area(){
        System.out.println("Inside area for rectangle\n");
        return dim1 * dim2;
    }
}

class Trangle extends Figure{
    Trangle(double a,double b)
    {
      super(a,b);
    }

    double area(){
        System.out.println("Inside area for Trangle\n");
        return dim1 * dim2 / 2;
    }
}

class AbstractAreas {
  public static void main(String args[]){
//    Figure f1 = new Figure(10,10);  // because abstract classes ke objects nhi bnte hain
   Rectangle r = new Rectangle(10,10);
   Trangle t = new Trangle(20, 20);
   System.out.println(t.area());
   System.out.println(r.area());
  }
}