package ToStringMethod;

public class Car {
		 String make = "Ford";
		 String model = "Mustang";
		 String color = "red";
		 int year = 2021;
		 //when we canot use the toString() method then we will print all the values in line by line 
		 //Eg:system.out.println(c.make);
		 //system.out.println(c.model);
		 public String toString() {
		  return make +"\n"+model+"\n"+color+"\n"+year;
		 } 
		}
