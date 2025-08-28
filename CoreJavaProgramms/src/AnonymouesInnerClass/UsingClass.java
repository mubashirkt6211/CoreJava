package AnonymouesInnerClass;
class ms{
	void message() {
		System.out.println("Hi Da");
	}
}
//class B extends ms{
//	void message() {
//		System.out.println("Hi bro");
//	}
//}

public class UsingClass {
public static void main(String[] args) {
	ms s=new ms() {
		void message() {
			System.out.println("Hi Machu");
		}
	};
	s.message();
}
}


//when we have to change the implemntaion of message we dont create another class to override the method 
//instead using anonymous inner class we can define and instatiated in single expression
