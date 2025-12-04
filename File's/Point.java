class Point{
    int x;
    int y;
        
    void setpoint(int x,int y){
        this.x = x;
        this.y = y;		
    }	
	
	void showpoint(){
	    System.out.print(" " + x + " , " + y + " " );
	}
	
	void compare(Point p){
	    if(x > p.x){
           System.out.print("Nearest point is: " );
		   p.showpoint();
        }	
        else {
            System.out.print("Nearest point is: " );
			showpoint(); 
        }     		
	}
}