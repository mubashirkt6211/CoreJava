package ThreadSynchorinazation;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		task t=new task();
		threadone t1=new threadone(t);
		threadtwo t2=new threadtwo(t);
		t1.start();
		t2.start();
		
		
//		task task=new task();
//		threadone t3=new threadone(task);
//		threadtwo t4=new threadtwo(task);
//		t3.start();
//		t4.start();
		
		//the output has not print in properly 

	}

}
