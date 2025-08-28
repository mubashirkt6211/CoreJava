package thread;

import java.util.Scanner;

//Interface definition for Shape
interface Shape {
 // Method to calculate and return the volume of the shape
 double getVolume();
}

//Sphere class implements Shape interface
class Sphere implements Shape {
 private double radius;

 // Constructor to initialize the radius of the Sphere
 public Sphere(double radius) {
     this.radius = radius;
 }

 // Implementing getVolume() to calculate the volume of the Sphere
 @Override
 public double getVolume() {
     return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3); // Volume of a sphere: (4/3) * π * r^3
 }
}

//Cylinder class implements Shape interface
class Cylinder implements Shape {
 private double radius;
 private double height;

 // Constructor to initialize the radius and height of the Cylinder
 public Cylinder(double radius, double height) {
     this.radius = radius;
     this.height = height;
 }

 // Implementing getVolume() to calculate the volume of the Cylinder
 @Override
 public double getVolume() {
     return Math.PI * Math.pow(radius, 2) * height; // Volume of a cylinder: π * r^2 * h
 }
}

public class sample {
	   public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Getting user input for Sphere
	        System.out.print("Enter the radius of the Sphere: ");
	        double sphereRadius = scanner.nextDouble();
	        Shape sphere = new Sphere(sphereRadius); 
	        
	        // Creating Sphere object with user input
	        System.out.println("\nVolume of Sphere with radius  : " + sphere.getVolume());

	        // Getting user input for Cylinder
	        System.out.print("Enter the radius of the Cylinder: ");
	        double cylinderRadius = scanner.nextDouble();
	        System.out.print("Enter the height of the Cylinder: ");
	        double cylinderHeight = scanner.nextDouble();
	        Shape cylinder = new Cylinder(cylinderRadius, cylinderHeight);  // Creating Cylinder object with user input

	        // Displaying the volume for Sphere
	        

	        // Displaying the volume for Cylinder
	        System.out.println("Volume of Cylinder with radius " + cylinder.getVolume());

	        scanner.close();
	    }
}
