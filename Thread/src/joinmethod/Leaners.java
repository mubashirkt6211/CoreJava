package joinmethod;

public class Leaners extends Thread {
@Override
public void run() {
	try {
		System.out.println("Learning started");
		Thread.sleep(2000);
		System.out.println("Learning ended");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
