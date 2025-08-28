package Method;
abstract class Demo{//abstract class
	abstract void message();//abstract method declaration
	{
		//no body its a abstract method
	}
}
public class AbstarctMethod extends Demo{
	@Override
	void message() {
		// TODO Auto-generated method stub
		System.out.println("its a abstract method");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbstarctMethod a=new AbstarctMethod();
		a.message();

	}
}
