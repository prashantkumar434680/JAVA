// call this file boxdemo.java
class Box {
    double width;
    double height;
    double depth;
}

// This class declares an object of type box
public class BoxDemo {
    public static void main(String[] args) {
        Box mybox = new Box();
        double vol;

        // assign value's to mybox's instance variable
        mybox.width = 10;
        mybox.height = 20;
        mybox.depth = 15;

        // compute volume of box
        vol = mybox.width * mybox.height * mybox.depth ;
        System.out.println("Volume is: " + vol);
    }
}
