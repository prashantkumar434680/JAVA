class T2{
    int a,b;
	
	void setdata(int x, int y)
	{
	   a = x;
	   b = y;
	   System.out.println("A is: " + a + "B is: " + b );
	}
	
	class Test{
		public static void main(String arg[]){
	   T2 t1 = new T2();
	   //t1.a = 10;
	   //t1.b = 20;
	   t1.setdata(10,20);
	}
}
}