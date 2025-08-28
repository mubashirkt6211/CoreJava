package ArrayList;
import java.util.*;
public class duplicatePrevent {
    public static void main(String[] args) {
        // Create an ArrayList of integers
        ArrayList<Integer> numbers = new ArrayList<>();

        // Adding elements to the ArrayList with duplication check
        addElement(numbers, 10);
        addElement(numbers, 20);
        addElement(numbers, 30);
        addElement(numbers, 10);  // Duplicate element
        addElement(numbers, 50);
        addElement(numbers, 20);  // Duplicate element

        // Print the ArrayList after adding elements
        System.out.println("ArrayList without duplicates: " + numbers);
    }

    // Method to add elements to the ArrayList and prevent duplicates
    public static void addElement(ArrayList<Integer> list, int element) {
        // Check if the element is already in the list
        if (!list.contains(element)) {
            list.add(element);  // Add element if not present
        } else {
            System.out.println("Element " + element + " is already present in the list.");
        }
    }
}
