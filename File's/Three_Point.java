class Point3d{
   Point point;
   int z;
   
   Point3d(){
	   point = new Point();
   }
   void setpoint3d(int x, int y, int z){
        point.setpoint(x,y);
		this.z = z;
   }
   
   void showpoint3d(){
        point.showpoint();
		System.out.print(" ," + z);
   }
   
   void compare3d(Point3d p){
        if (this.point.x > p.point.x) {
            System.out.print("\nNearest 3D point is: ");
            p.showpoint3d();
        } else {
            System.out.print("\nNearest 3D point is: ");
            this.showpoint3d();
        }
   }
}

class Three_Point{
    public static void main(String arg[]){
        Point3d p1 = new Point3d();
		Point3d p2 = new Point3d();
        p1.setpoint3d(10,20,30);
        p2.setpoint3d(40,80,50);

        p1.showpoint3d();
        p2.showpoint3d();

        p1.compare3d(p2);   		
    }	
}