package joinmethod;

public class OfficerSign extends Thread{
@Override
public void run() {
	try {
		System.out.println("Officer Checking the papers");
		Thread.sleep(2000);
		System.out.println("Officer Signed");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
