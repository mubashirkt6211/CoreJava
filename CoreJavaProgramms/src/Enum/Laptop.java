package Enum;

public class Laptop {
enum laptops{
	macbook(130000),hp(80000),acer,ausu(9000);
	
    private int price;
	private laptops(int price) {
		this.price=price;
	}
	private laptops() {
		//this is a default constructor of acer
		 price=45000;
		 //we give the price in here also
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
}
public static void main(String[] args) {
	laptops lap=laptops.acer;
	System.out.println(lap+" "+lap.price);
//	for(laptops lap:laptops.values()) {
//		System.out.println(lap+" "+lap.price);
//	}
}
}


//We can not extend the enum with any other class.
//We can define constructors and methods in an enum. Creation of our constructors and variables is also possible in an enum.
// we use default constructor here in this program the acer lap have default constructor and then we can pass the price of it in there