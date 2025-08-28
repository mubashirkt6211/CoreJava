package usingsynchorinzedblock;



public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task t=new Task();
		threadone t1=new threadone(t);
		threadtwo t2=new threadtwo(t);
		t1.start();
		t2.start();
		
	}
	}

//using synchronized block.we will define the task in synchronized block.here also used the thread blocking method
