package ArrayLargestNumber;

public class ArraySmallest {
public static void main(String[] args) {
	int arr []= {400,300,240,23,74,2};
	int smallest=arr[0];
	for(int i=0;i<=arr.length-1;i++) {
		if(arr[i]<smallest) {
			smallest=arr[i];
		}
	}
	System.out.println(smallest);
}
}
