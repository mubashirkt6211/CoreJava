package usingsynchorinzedkeyword;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task t=new Task();
		threadone t1=new threadone(t);
		treadtwo t2=new treadtwo(t);
		t1.start();
		t2.start();

	}

}
///synchronization using synchronized keyword . use the synchronized keyword it will lock the any one of thread and all the execution will happen then release the block
///and then execute the remaning thread