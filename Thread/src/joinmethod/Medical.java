package joinmethod;

public class Medical extends Thread{
@Override
public void run() {
	try {
		System.out.println("medical started");
		Thread.sleep(2000);
		System.out.println("medical ended");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
