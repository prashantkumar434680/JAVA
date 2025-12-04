class CSData
{
	int count;
	public void do_something(int x)
	{   synchronized(this)
			{
		count = x;
		for(int j=0;j<50;j++)
		{
			
			count=count+j;
			System.out.println(Thread.currentThread().getName()+"  "+count);
			try
			{
				Thread.sleep(1000);
			}
			catch(Exception e)
			{
			}
			}
		}
	}
	public void show()
	{  
		synchronized (this) {
			for(int i=1000;i<3000;i++)
			{
				count =count + i;
				System.out.println(Thread.currentThread().getName()+"  "+count);	
			 try{ 
				Thread.sleep(1000);
			}
			catch(Exception e){
	
			}
			}
	    }
	}
}
class Myth extends Thread
{
	CSData ob;
	int i;
	public Myth(int i, CSData ob)
	{
		this.i=i;
		this.ob=ob;
	}
	public void run()
	{
		
		ob.do_something(i);
		
	}
}
class Myth2 extends Thread
{
	CSData ob;
	int i;
	public Myth2(int i, CSData ob)
	{
		this.i=i;
		this.ob=ob;
	}
	public void run()
	{
		ob.show();
	}
}
class Test_CS
{
	public static void main(String ar[])
	{
			CSData ob1=new CSData();
			Myth t1=new Myth(100, ob1);
			Myth t2=new Myth(200, ob1);
			Myth2 t3=new Myth2(200, ob1);
			t3.start();
			t1.start();
			t2.start();
	}
}