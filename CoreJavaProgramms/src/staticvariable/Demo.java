package staticvariable;
class Mobile{
	String brand;
	int price;
	String network;
//	String name;
	static String name;//in this case the name of phone is here same so thats why it is decalred as static
	//static members accesed by ClassName.Membername
	//when we change the name of mobile it will effect all instance of the class-111111
	
	public void show() {
		System.out.println(brand+" : "+price+" : "+name);
	}
	
}

	

	public class Demo {
		public static void main(String[] args) 
		{
			Mobile obj1=new Mobile();
			obj1.brand="Apple";
			obj1.price=1500;
			//obj1.name="SmartPhone";
			Mobile.name="SmartPhone";
			
			Mobile obj2=new Mobile();
			obj2.brand="Samsung";
			obj2.price=1700;
			//obj2.name="SmartPhone";
			Mobile.name="SmartPhone";
			
			//obj1.name="Phone";
			Mobile.name="SmartPhone";
//			Mobile.name="Phone";-111111
			
			obj1.show();
			obj2.show();
			
			//System.out.println(obj1.brand);

		
		}
	}

