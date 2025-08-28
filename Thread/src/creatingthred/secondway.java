package creatingthred;

public class secondway implements Runnable{
	@Override
	public void run() {//in this run method we will assign the task 
		// TODO Auto-generated method stub
		for(int i=5;i>=1;i--) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		secondway s=new secondway();//create the object of the subclass
		Thread t=new Thread(s);//in implementing Runnnable case we have to create the object of the thread class and pass the subclass
		//object refernce into the thread constructor 
		t.start();
		
		//the best way in thread creation is implementing the runnable interface beacuse we can extend another class beacuce it is an interface
		// extending thread we canot extend another class when its happen the mutliple inheritance is happen. in java multiple inheritance is not possible
		//but in interface case we can acheive multiple inheritance

	}

	

}
