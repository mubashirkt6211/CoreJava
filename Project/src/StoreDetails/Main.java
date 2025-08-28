package StoreDetails;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.println("WELCOME TO OUR STORE");
		System.out.println("------------------------------");
		Departmentalstore d=new Departmentalstore();
		Scanner sc=new Scanner(System.in);
		d.productadd();
		int choice=1;
		while(choice==1) {
			d.displayproducts();
			d.buyproducts();
			System.out.println("Enter 1 to continue ");
			choice=sc.nextInt();
		}
		d.checkout();
	}

}
