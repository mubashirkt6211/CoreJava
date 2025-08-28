package usingstatickeyword;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task t=new Task();
		threadone t1=new threadone(t);
		threadtwo t2=new threadtwo(t);
		t1.start();
		t2.start();
		
		Task task=new Task();
		threadone t3=new threadone(task);
		threadtwo t4=new threadtwo(task);
		t3.start();
		t4.start();

	}

}
//we here crate two object of Task .in this we will use static keyword along with synchronized in the declaration of method 
//using static keyword it will lock the class in another case it will method