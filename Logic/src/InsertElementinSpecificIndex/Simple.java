package InsertElementinSpecificIndex;

import java.util.Scanner;

public class Simple {

    public static void main(String[] args) {
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 array elements:");

        for (int i = 0; i < arr.length; i++) {  // Fixed loop condition
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the position to insert the new element (0 to " + arr.length + "):");
        int position = sc.nextInt();

        if (position < 0 || position > arr.length) {
            System.out.println("Invalid position!");
            return;
        }

        System.out.println("Enter the element to insert:");
        int value = sc.nextInt();

        // Create a new array with size + 1
        int[] newArr = new int[arr.length + 1];

        for (int i = 0, j = 0; i < newArr.length; i++) {
            if (i == position) {
                newArr[i] = value;
            } else {
                newArr[i] = arr[j++];
            }
        }

        System.out.println("Array after insertion:");
        for (int num : newArr) {
            System.out.print(num + " ");
        }
    }
}
