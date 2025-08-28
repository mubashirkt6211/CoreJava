package DeamonThread;

public class Sample extends Thread{
@Override
public void run() {
	for(int i=0;i<=5;i++) {
		System.out.println(i);
	}
}
public static void main(String[] args) {
	System.out.println("hello");
	Sample s=new Sample();
	s.setDaemon(true);
	s.start();
}
}
