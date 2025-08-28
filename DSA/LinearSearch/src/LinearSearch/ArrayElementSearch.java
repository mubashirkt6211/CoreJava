package LinearSearch;

public class ArrayElementSearch {

    // Returns index of the target element or -1 if not found
    public static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i; // Return index instead of value
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 50, -23, 85, 9, -34, 45,  83,50,34};
        int target = 85;

        int index = linearSearch(numbers, target);

        if (index != -1) {
            System.out.println("Found at index: " + index);
        } else {
            System.out.println("Not Found");
        }
    }
}
