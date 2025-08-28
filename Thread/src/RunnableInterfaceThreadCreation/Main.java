package RunnableInterfaceThreadCreation;
//class Hi implements Runnable{
//
//	@Override
//	public void run() {
//		// TODO Auto-generated method stub
//		for(int i=0;i<=10;i++) {
//			System.out.println("Hi");
//		}
//	}
//	
//}


//class Hello implements Runnable{
//	@Override
//	public void run() {
//		// TODO Auto-generated method stub
//		for(int i=0;i<=10;i++) {
//			System.out.println("Hello");
//		}
//	}
//
//}
public class Main {
	public static void main(String[] args) {
		Runnable r1=()-> {
				// TODO Auto-generated method stub
				for(int i=1;i<=5;i++) {
					System.out.println(i);
				}
		};
		Runnable r2=  ()->  {
				// TODO Auto-generated method stub
				for(int i=5;i>=1;i--) {
					System.out.println(i);
				}
		
		};
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		t1.start();
		t2.start();
	}

}

//Runnable Interface is a functional interface(single abstract method only) so we can use lambda expression here
