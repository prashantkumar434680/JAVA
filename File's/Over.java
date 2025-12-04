class A {
    int i;
	int j;
	A(int i,int j){
	   this.i = i;
	   this.j = j;
	}
	void show(){
	   System.out.print("i and j is: " + i + " " + j);
	}
}

class B extends A{
    int k;
	B(int i,int j,int k){
	super(i,j);
	this.k = k;
	}
	
	void show(String msg){
	//super.show();
	System.out.print("k is: " + k);
	}
}

class Over{
   public static void main(String args[])
   {
     B b1 = new B(10,20,30);
	 b1.show();
	 b1.show("k is: ");
   }
}