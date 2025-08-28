package ArrayLargestNumber;

public class Demo {
public static void main(String[] args) {
	int arr[]= {10,20,30,40,50,300,450,540};
	int largest=arr[0];
	for(int i=0;i<=arr.length-1;i++) {
		if(arr[i]>largest) {
			largest=arr[i];
		}
	}
	System.out.println(largest);
}
}
