package creatingthred;

public class firstway extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		firstway f=new firstway();
		f.start();

	}

}
