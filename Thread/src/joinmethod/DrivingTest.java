package joinmethod;

public class DrivingTest extends Thread{
@Override
public void run() {
	try {
		System.out.println("Test started");
		Thread.sleep(2000);
		System.out.println("Test Ended");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
//sleep()-The method sleep() is being used to halt the working of a thread for a given amount of time. 
//The time up to which the thread remains in the sleeping state is known as the sleeping time of the thread. 
//After the sleeping time is over, the thread starts its execution from where it has left.