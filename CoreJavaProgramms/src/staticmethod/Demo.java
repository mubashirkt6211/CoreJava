package staticmethod;
class Mobile{
	String brand;
	int price;
	String network;
//	String name;
	static String name;
	
	public void show() {
		System.out.println(brand+" : "+price+" : "+name);
	}
	
	public static void show1()
	{
		System.out.println("in static method");//we can call static method simply classname.methodname
		System.out.println("-----------------------------------");
//		
	}
	//we canot use non static members in an static method 
	public static void show2(Mobile obj1) {//here accept the object refernce pass from down  -111111
		System.out.println(obj1.brand+" : "+ obj1.price +" : "+name);//and refer into it
		
	}
}

	

	public class Demo {
		public static void main(String[] args) 
		{
			Mobile obj1=new Mobile();
			obj1.brand="Apple";
			obj1.price=1500;
			//obj1.name="SmartPhone";
			Mobile.name="SmartPhone";//static variable access Classname.membername
			
			Mobile obj2=new Mobile();
			obj2.brand="Samsung";
			obj2.price=1700;
			//obj2.name="SmartPhone";
			Mobile.name="SmartPhone";
			
			//obj1.name="Phone";
			Mobile.name="SmartPhone";
			
			obj1.show();//-11111
			obj2.show();
			
			Mobile.show1();
			Mobile.show2(obj1);//inorder to access non-static members in static method here we pass the object refernce -11111
			
			//System.out.println(obj1.brand);

		
		}
	}



