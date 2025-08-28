package StoreDetails;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Departmentalstore {
Scanner sc=new Scanner(System.in);
Map<Integer, Product> db=new LinkedHashMap<Integer, Product>();
double totalBill=0.0;
void productadd() {
	db.put(1, new Product("Choclates", 15, 10));
	db.put(2, new Product("Biscuts", 20, 20));
	db.put(3, new Product("ice-cream", 30, 5));
}
void displayproducts() {
	Set<Integer> keys=db.keySet();
	for(Integer key:keys) {
		Product p=db.get(key);
		System.out.println("Enter the "+ key + "to order "+p.getProductname());
		System.out.println("Available Quantity : "+ p.getProductquantity());
		System.out.println("Cost : Rs. "+ p.getProductprice());
	}
}
void buyproducts() {
	System.out.println("Enter the choice : ");
	int choice=sc.nextInt();
	Product p=db.get(choice);
	if(p!=null) {
		System.out.println("Enter the quantity : ");
		int quantity=sc.nextInt();
		if(quantity<=p.getProductquantity()) {
			double productcost=quantity*p.getProductprice();
			p.setProductquantity(p.getProductquantity()-quantity);
			totalBill=totalBill+productcost;
			System.out.println("PURCHASED : "+ quantity +" "+p.getProductname());
			System.out.println("Current product cost is :"+productcost);
			System.out.println("Total Bill is now :"+totalBill);
		}
		else {
			System.out.println("Insufficient quantity    SORRY!");
			System.out.println("Available Quantity is :"+p.getProductquantity());
		}
	}
	else {
		System.out.println("Invalid Choice Enter the correct choice");
	}
}
void checkout() {
	System.out.println("Thanks for coming visit again");
	System.out.println("Your Bill amount is :"+ totalBill);
}
}
