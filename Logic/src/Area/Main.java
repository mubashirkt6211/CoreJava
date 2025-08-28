package Area;
import java.util.Scanner;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input sides of the triangle
        System.out.print("Enter side a of the triangle: ");
        double a = scanner.nextDouble();

        System.out.print("Enter side b of the triangle: ");
        double b = scanner.nextDouble();

        System.out.print("Enter side c of the triangle: ");
        double c = scanner.nextDouble();

        // Calculate semi-perimeter
        double s = (a + b + c) / 2;

        // Calculate area using Heron's formula
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        // Output the result
        System.out.println("The area of the triangle is: " + area);

        scanner.close();
    }
}

