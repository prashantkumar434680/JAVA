
class Buffer {

    int count;
    int flag;

    synchronized public void setCount() {
        for (int i = 0; i < 50; i++) {
            try {
                Thread.sleep(1000);

                if (flag != 0) {
                    this.wait();
                } else {
                    int randomNum = (int) Math.random() * 100;

                    System.out.println(Thread.currentThread().getName() + " Update count from " + count + " to" + randomNum);
                    count = randomNum;
                    flag = 10;

                    this.notify();
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }

    }
       
	synchronized public void unsetCount() {
        for (int i = 0; i < 50; i++) {
            try {
                Thread.sleep(1000);
                if (flag == 0) {
                    this.wait();
                } else {
                    System.out.println(Thread.currentThread().getName() + " Unsetting Counting from " + count + " to" + -1);
                    count = -1;
                    flag = 0;
                    this.notify();
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class CountSet extends Thread
{
	Buffer b;
	public CountSet(Buffer ob){
		b = ob;
	}
	public void run(){
		b.setCount();
	}
}
 
class CountUnset extends Thread
{
	Buffer b;
	public CountUnset(Buffer ob){
		b=ob;
	}
	public void run(){
		b.unsetCount();
	}
}

class Test_ith {

    public static void main(String ar[]) {
      Buffer ob = new Buffer();
	  CountSet t1 = new CountSet(ob);
	  CountUnset t2 = new CountUnset(ob);
	  t1.start();
	  t2.start();
    }
}
