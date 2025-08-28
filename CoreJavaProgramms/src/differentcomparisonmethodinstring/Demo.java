package differentcomparisonmethodinstring;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int a1=5;
//		int b1=5;
//		if(a1==b1) {
//			System.out.println("the numbers are same"); //==method work in integer values
//		}else {
//			System.out.println("the numbers are not same");
//		}
		// o/p= the numbers are same
		
		//== method work properly in int datatype 
		// now using == in string type
		
//		String s1=new String("jhon");
//		String s2=new String("jhon");
//		if(s1==s2) {
//			System.out.println("the string are same"); // in this case == operator will check the refernce pointing to the
//		same value if it is same then return true else false
//		}else {
//			System.out.println("the string are not same");
//		}
// o/p= the string are not same
		
		String s1=new String("jhon");
		String s2=new String("jhon");
		if(s1.equals(s2)) {
			System.out.println("the string are same"); 
		}else {
			System.out.println("the string are not same");
		}
		//o/p=the string are same
		//reason the .equals() will check the content of the string object
	}

}
