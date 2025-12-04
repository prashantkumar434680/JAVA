class Point{
   int x;
   int y;
 
   void setv(int a , int b){
       x = a;
	   y = b;
   }
   void display(){
      System.out.println("point is: (" + x + ", " + y +")");  
   }
   
   static void near(Point p1, Point p2){ 
	     if (p1.x < p2.x ){
			 System.out.println("Nearest to the x point is: (" + p1.x +", " + p1.y + ")");
		 }
		 else  
			System.out.println("Nearest to the x point is: (" + p2.x +", " + p2.y + ")"); 
        } 
    static void Slope(Point p1, Point p2){
	   double Y = (double)(p2.y - p1.y);
	   double X = (double)(p2.x - p1.x);
	   
	   double ans = (double)(Y/X);
	   
	   System.out.println("Slop is: " + ans);
	}
}

class Slope{
    	
    
    public static void main(String agr[])
	{
	  Point p1 = new Point();
	  Point p2 = new Point();
	  p1.setv(10,20);
	  p2.setv(30,40);
	  p1.display();
	  p2.display();
	   
	  Point.near(p1,p2);  
	  Point.Slope(p1,p2);
	}
	
}