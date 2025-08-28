package ThreadRaceCondition;

public class ThreadTwo extends Thread{
Task t2;
public ThreadTwo(Task t2) {
	this.t2=t2;
}
@Override
	public void run() {
		t2.condition2();
	}
}
