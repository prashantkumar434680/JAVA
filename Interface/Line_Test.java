class Point {
   int x;
   int y;
   
   void setvalues(int x, int y){
     this.x = x;
     this.y = y; 	 
   }
   
   void show(){
   System.out.println("Point is : " + x + "," + y);    
   }
   
   void compare(Point p){
    if(x > p.x)
	{
	 System.out.println("Nearest point is : " + p.x + "," + p.y);
	}
	else{
	System.out.println("Nearest point is: " + x + "," + y);
	}
	}
}

class Line {
   Point sp,ep;
   double slope;
   
   void setLine(Point p1,Point p2){
    sp = new Point();
	ep = new Point();
	
	sp = p1;
	ep = p2;
   }   

   void slope(){
   slope = (ep.x - sp.x)/(ep.y - sp.y);
   System.out.println("Slope is: " + slope);
   }
   
   void NearestPoint(){
   sp.compare(ep); 
   }
   void display(){
   sp.show();
   ep.show();
   }
}

class Line_Test {
 public static void main(String[] args){
 Point p1 = new Point();
 Point p2 = new Point();
 p1.setvalues(2,4);
 p2.setvalues(6,8);
 Line l1 = new Line();
 l1.setLine(p1,p2);
 l1.display();
 l1.slope();
 }
}
 