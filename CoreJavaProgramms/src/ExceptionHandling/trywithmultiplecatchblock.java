package ExceptionHandling;

public class trywithmultiplecatchblock {
public static void main(String[] args) {
	int i=2;
	int j=10;
	int nums[]=new int[5];
	String str=null;
	try {
		int result=j/i;
		System.out.println(nums[5]);
		System.out.println(str.length());
	} catch (ArithmeticException e) {
		// TODO: handle exception
		System.out.println("Arithemetic Exception");
	}catch (ArrayIndexOutOfBoundsException e) {
		// TODO: handle exception
		System.out.println("Stay in your limit");
	}catch (Exception e) {
		// TODO: handle exception
		System.out.println("Something wrong");
	}
	finally {
		System.out.println("iam finally running");
	}
	
	
}
}
