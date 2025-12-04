class Point{
    int x;
	int y;
	
	void setvalues(int a,int b){
	    x = a;
        y = b;		
	}
	void display(){
	    System.out.println("(" + x + " , " + y + " )" );
	}
	void compare(Point p){
	    if(x > p.x){
           System.out.println("Nearest point is: " );
		   p.display();
        }	
        else {
            System.out.print("Nearest point is: " );
			display(); 
        }     		
	}
}
class Main{
   public static void main(String args[]){
       Point p1 = new Point();
	   Point p2 = new Point();
	   p1.setvalues(5,10);
	   p1.display();
	   p2.setvalues(1,20);
	   p2.display();
	   
	   p2.compare(p1);
   }
}