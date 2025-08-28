package stringisimmutable;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="mubashir";  //Stroed in String pool 
		System.out.println(name);
		name="kt";
		System.out.println(name);//here we canot change the value instead create new value and point to it // imp=String is immutable canot change the value
		String name1="mubashir"; //when we use same value with an another variable then jvm will check the value is-
		//present in the sring pool if it is present it will pont
		                         //to that value 
		 String name2=new String("mubashir"); //using NEW keyword then the value is stored in the outside of String pool and pointing to it
//		System.out.println(name==name1);  true
		 
//		 System.out.println(name==name2);  //false reason pointing to the value stord inthe outside of the string pool
	}

	
	}


