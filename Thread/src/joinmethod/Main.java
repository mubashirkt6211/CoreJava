package joinmethod;

public class Main {
public static void main(String[] args) throws InterruptedException {
	Medical m=new Medical();
	m.start();
	m.join();
	
	Leaners l=new Leaners();
	l.start();
	l.join();
	
	DrivingTest d=new DrivingTest();
	d.start();
	d.join();
	
	OfficerSign o=new OfficerSign();
	o.start();
	o.join();
}
}
/// The join() method in Java is permits one thread to wait until the other thread to finish its execution. 