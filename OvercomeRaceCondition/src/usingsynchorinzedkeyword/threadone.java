package usingsynchorinzedkeyword;

public class threadone extends Thread{
	Task t1;
	public threadone(Task t1) {
		this.t1=t1;
	}
	
	
	@Override
	public void run() {
		t1.race1();
	}

}
