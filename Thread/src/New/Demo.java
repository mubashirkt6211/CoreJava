package New;
  class Hi extends Thread{
	  public synchronized void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Hi");
		}
	}
  }
  class Hello extends Thread{
	  @Override
	public synchronized void run() {
		  for(int i=0;i<10;i++) {
				System.out.println("hello");
			}
	}
  }
public class Demo {
public static void main(String[] args) {
  Hi d=new Hi();
  Hello h=new Hello();
  
//    System.out.println(d.getPriority());// to know the priority of Hi thread
//    h.setPriority(10);// to set priority of Hello thread  10-maxpriority,5-default,1-minpriority
  
  d.start();
 h.start();
  }
}
