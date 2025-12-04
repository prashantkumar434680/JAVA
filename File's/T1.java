class Book{
  String name;
  String author;
  int id;
  
  void show(){
    System.out.println("Book name: "+name + " id: "+ id +" author: "+ author);
  }
  }
  
  class T1{
    public static void main(String arg[]){
	    Book B1 = new Book();
		B1.name = "Java";
		B1.id = 12345;
		B1.author = "Prashant";
		B1.show();
	}
  }