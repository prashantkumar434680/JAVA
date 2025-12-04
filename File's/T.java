class P{
   int a,b;
   static int x;
   
   void show(){
     a =10;
	 b = 20;
	 x = 30;
	 System.out.println(" " + a +" "+ b +" "+c);
   }
	 static void display(){
	    a = 40;
		System.out.println(x);
		}
 
}

class T{
   public static void main(){
     T o1 = new T();
	 T o2 = new T();
	 o2.x = 40;
	 T.x = 50;
	 T.display();
   }
}