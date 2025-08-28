package Method;
public class UserdefinedMethod {
	public  void  findevenorodd(int num) {
		if(num%2==0) {
			System.out.println("the number is even");
		}
		else {
			System.out.println("the number is odd");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UserdefinedMethod a=new UserdefinedMethod();
		a.findevenorodd(10);
	}
}
//The method written by the user or programmer is known as a user-defined method. These methods are modified according to the requirement.