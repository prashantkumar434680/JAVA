class Point {
   int x;
   int y;
   
   void setValues(int a, int b){
      x = a;
	  y = b;
   }
   
   void display(){
     System.out.println("("+x+","+y+")");
   }
   
   void compare(Point p){
     if(x>p.x){
	  System.out.println("This is the nearest point ");
	  p.display();
	 }
	 else{
	  System.out.println("This is the nearest point ");
	  display();
	 }
   }
}

class Main{
public static void main(String args[]){
   Point p1 = new Point();
   Point p2 = new Point();
   p1.setValues(5,10);
   p2.setValues(1,20);
   p1.display();
   p2.display();
   p2.compare(p1);
   }
}