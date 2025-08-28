package ThreadRaceCondition;

public class ThreadOne extends Thread{
Task t1;

public ThreadOne(Task t1) {
	this.t1 = t1;
}
@Override
public void run() {
	t1.condition1();
}
}
