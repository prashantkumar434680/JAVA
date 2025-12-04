class Point{
    int x;
    int y;
    
    void setvalues(int a, int b){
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

class Line{
    Point sp, ep;

    void setLine(int x1, int y1, int x2, int y2){
        sp = new Point();
        ep = new Point();
        
        sp.setvalues(x1, y1);
        ep.setvalues(x2, y2);
    }

    void setLinepoints(Point p1, Point p2){
        sp = p1;
        ep = p2;
    }

    void display(){
        sp.display();
        ep.display();           
    }
        
    void slope(){
        double X = ep.x - sp.x;
        double Y = ep.y - sp.y;
            
        double answer = X / Y;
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
