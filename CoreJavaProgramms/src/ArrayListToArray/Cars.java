package ArrayListToArray;

public class Cars implements Comparable<Cars>{
private String  brand;
private String model;
private int topspeed;
public Cars(String brand, String model, int topspeed) {
	super();
	this.brand = brand;
	this.model = model;
	this.topspeed = topspeed;
}
public String getBrand() {
	return brand;
}
public void setBrand(String brand) {
	this.brand = brand;
}
public String getModel() {
	return model;
}
public void setModel(String model) {
	this.model = model;
}
public int getTopspeed() {
	return topspeed;
}
public void setTopspeed(int topspeed) {
	this.topspeed = topspeed;
}
@Override
public String toString() {
	return "Cars [brand=" + brand + ", model=" + model + ", topspeed=" + topspeed + "]";
}
@Override
public int compareTo(Cars o) {
	// TODO Auto-generated method stub
	return this.getBrand().compareTo(o.getBrand());
}


}
