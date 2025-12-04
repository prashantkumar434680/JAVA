class Box{
  double width;
  double height;
  double depth;
  
  Box(double width,double height,double depth){
    this.width = width;
	this.height = height;
	this.depth = depth;
  }
  
  Box(){
    width = -1;
	depth = -1;
	height = -1;
  }
  
  Box(double len){
    width = height = depth = len;
  }
  double volume(){
    return width * height * depth;
  }
}

class OverloadCons{
    public static void main(String args[]){
	Box mybox1 = new Box(10,20,30);
	Box mybox2 = new Box();
	Box mybox3 = new Box(10);
	
	double vol;
	vol = mybox1.volume();
	System.out.println("Volume of mybox1 is: " + vol);
	
	vol = mybox2.volume();
	System.out.println("Volume of mybox2 is: " + vol);
	
	vol = mybox3.volume();
	System.out.println("Volume of mybox3 is: " + vol);
}
}