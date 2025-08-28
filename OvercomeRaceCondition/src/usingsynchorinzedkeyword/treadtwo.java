package usingsynchorinzedkeyword;

public class treadtwo extends Thread{
	Task t2;
	public treadtwo(Task t2) {
		this.t2=t2;
	}
@Override
public void run() {
	t2.race2();
}
}
