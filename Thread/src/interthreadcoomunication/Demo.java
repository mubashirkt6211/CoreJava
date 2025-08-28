package interthreadcoomunication;

public class Demo extends Thread{
	int slary=0;
	@Override
	public void run() {
		synchronized (this) {
			for(int i=0;i<5;i++) {
				slary=slary+100;
			}
			this.notify();
		}
		
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Demo d=new Demo();
		d.start();
		synchronized(d) {
			d.wait();
		}
		System.out.println(d.slary);
		
		

	}

}
