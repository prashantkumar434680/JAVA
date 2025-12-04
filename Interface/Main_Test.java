
abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double getArea();
	abstract double getPerimeter();
	abstract void getProperties();
	abstract void fillColor(String color);
	abstract String getColor();
	abstract void fillOutline(String color);
}

class Rectangle extends Main_Test{
    double height;
    double width;	

    Rectangle(double height,double width,String color)
    {
    super(color);
	 this.height = height;
	 this.width = width;
	}	
    public double getArea(){
     return height * width;
    }	
	
	public double getPerimeter(){
	 return 2 * (height + width);
	}
	
	public void getProperties(){
	  System.out.println("Height is: " + height + ", width is : " + width);
	}
	
	public void fillColor(String color){
	  	this.color = color;
    }

    public String getColor(){
	  	return color;
    } 

    public void fillOutline(String color){
	  	this.color = color;
    }	
	
}


class Circle extends Main_Test{
    double radious;	

    Circle(double radious,String color)
    {
     super(color);
	 this.radious = radious;
	}	
    public double getArea(){
     return 3.14 * radious;
    }	
	
	public double getPerimeter(){
	 return 2 * 3.14 * radious;
	}
	
	public void getProperties(){
	  System.out.println("Radious is: " + radious );
	}
	
	public void fillColor(String color){
	  	this.color = color;
    }

    public String getColor(){
	  	return color;
    } 

    public void fillOutline(String color){
	  	this.color = color;
    }	
	
}


class Square extends Main_Test{
    double dimension;	

    Square(double dimension,String color)
    {
     super(color);   
	 this.dimension = dimension;
	}	
    public double getArea(){
     return dimension * dimension;
    }	
	
	public double getPerimeter(){
	 return 4 * dimension;
	}
	
	public void getProperties(){
	  System.out.println("dimension is: " + dimension );
	}
	
	public void fillColor(String color){
	  	this.color = color;
    }

    public String getColor(){
	  	return color;
    } 

    public void fillOutline(String color){
	  	this.color = color;
    }	
	
}


class Trangle extends Main_Test{
    double dim1,dim2,dim3;

    Trangle(double dim1,double dim2,double dim3,String color)
    {
     super(color);   
	 this.dim1 = dim1;
	 this.dim2 = dim2;
	 this.dim3 = dim3;
	}	
    public double getArea(){
     // Calculate the area using Heron's formula
        double s = (dim1 + dim2 + dim3) / 2; // semi-perimeter
        double area = Math.sqrt(s * (s - dim1) * (s - dim2) * (s - dim3));
		return area;
    }	
	
	public double getPerimeter(){
	 return dim1 + dim2 + dim3;
	}
	
	public void getProperties(){
	  System.out.println("dimension 1st,2nd,3rd is: " + dim1 +"," + dim2 + "," + dim3);
	}
	
	public void fillColor(String color){
	  	this.color = color;
    }

    public String getColor(){
	  	return color;
    } 

    public void fillOutline(String color){
	  	this.color = color;
    }	
	
}

class PaintBoard  {
    double height;
    double width;
    Main_Test shape;

    PaintBoard(double height,double width){
        this.height = height;
        this.width = width;

    }

    void addShape(Main_Test shape){
        this.shape = shape;
        System.out.println("shape is added \n" + shape.getClass().getName());
    }
	
	void displayArea(Main_Test shape){
		System.out.println("Area is: " + shape.getArea());
	}
	
	void displayPerimeter(Main_Test shape){
	    System.out.println("Parimeter is: " + shape.getPerimeter());
	}
	
	void setColor(Main_Test shape,String color){
		shape.fillColor(color);
    }

    void displaycolor(Main_Test shape){
        System.out.println("Color is: " + shape.getColor()); 
    }		

}

class Main_Test {
   public static void main(String args[]){ 	
   //Rectanglr Properties 
   Rectangle r1 = new Rectangle(10,10,"Black");
   
   System.out.println("This is Rectangle...");
   r1.getProperties();
   System.out.println("Area is: " + r1.getArea());
   System.out.println("Perimeter is: " + r1.getPerimeter());
   System.out.println("Color is: " + r1.getColor());
   System.out.println(".........................");
   
   
   //Circle Properties
   Circle c1 = new Circle(5,"Yellow");
   System.out.println("This is Circle...");
   c1.getProperties();
   System.out.println("Area is: " + c1.getArea());
   System.out.println("Perimeter is: " + c1.getPerimeter());
   System.out.println("Color is: " + c1.getColor());
   System.out.println(".........................");
   
   
    //Square Properties
   Square s1 = new Square(5,"YellowGreen");
   System.out.println("This is Square...");
   s1.getProperties();
   System.out.println("Area is: " + s1.getArea());
   System.out.println("Perimeter is: " + s1.getPerimeter());
   System.out.println("Color is: " + s1.getColor());
   System.out.println(".........................");
   
   
    //Trangle Properties
   Trangle t1 = new Trangle(5,5,6,"Blue");
   System.out.println("This is Trangle...");
   t1.getProperties();
   System.out.println("Area is: " + t1.getArea());
   System.out.println("Perimeter is: " + t1.getPerimeter());
   System.out.println("Color is: " + t1.getColor());
   System.out.println(".........................");


   System.out.println("This is paintBoard object...\n");
   PaintBoard p1 = new PaintBoard(10, 20);
   Circle c2 = new Circle(100,null);

   p1.setColor(c1, "Green");
   p1.addShape(c2);
   p1.displayArea(c2);
   p1.displaycolor(c1);
}
}