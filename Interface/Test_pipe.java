import java.io.*;

class p extends Thread{
 PipedoutputStream pout;
 public p(PipedoutputStream pout){
   this.pout = pout;
 }
 public void run(){
  DataOutputStream dout = new DataOutputStream(pout);
  
  int i=0;
  while(i<=100){
  try{
    dout.writeInt(i);
	i++;
	System.out.println("Producer writes "+i);
  }
  catch(Exception e){}
  }
 }
}

class c extends Thread{
  PipedInputStream pin;
  public c(PipedInputStream pin){
    this.pin = pin;
  }
  
  public void run(){
    DataInputStream din = new DataInputStream(pin);
	while(true){
	 try{
	  int x = din.readInt();
	  System.out.println("Consumer reads "+x);
	 }
	 catch(Exception e){}
	}
  }
}

class Test_pipe{
  public static void main(String args[]){
  PipedInputStream pin = PipedInputStream();
  PipedOutputStream pout = new PipedOutputStream();
  
  pin.connect(pout);
  p t1 new p(pout);
  c t2 = new c(pin);
  t1.start();
  t2.start();
  }
}