package StoreDetails;

public class Product {
private String Productname;
private int Productquantity;
private int Productprice;
public Product(String productname, int productquantity, int productprice) {
	super();
	Productname = productname;
	Productquantity = productquantity;
	Productprice = productprice;
}
public String getProductname() {
	return Productname;
}
public void setProductname(String productname) {
	Productname = productname;
}
public int getProductquantity() {
	return Productquantity;
}
public void setProductquantity(int productquantity) {
	Productquantity = productquantity;
}
public int getProductprice() {
	return Productprice;
}
public void setProductprice(int productprice) {
	Productprice = productprice;
}
@Override
public String toString() {
	return "Product [Productname=" + Productname + ", Productquantity=" + Productquantity + ", Productprice="
			+ Productprice + "]";
}

}
