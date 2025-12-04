class Line{
  Point sp;
  Point ep;
  
  void setLine(int x1,int y1, int x2, int y2){
    Point p3 = new Point();
	Point p4 = new Point();
	
	p3.setValues(x1, y1);
    p4.setValues(x2, y2);
	ep = p4;
	sp = p3;
  }
  
  void setLinePoints(Point p1, Point p2){
    sp = p1;
	ep = p2;
  }
  
  void display(){
   ep.display();
   sp.display();
  }
  
  void slope(){
   double X = ep.x - sp.x;
   double Y = ep.y - sp.y;
   
   double answer = X/Y;
   System.out.println("Slope of line is: " + answer);
  }
}

 class Line_Test {
 public static void main(String[] args){
 Line l1 = new Line();
 l1.setLine(2, 10, 4, 20);
 l1.display();
 l1.slope();
 }
 }
