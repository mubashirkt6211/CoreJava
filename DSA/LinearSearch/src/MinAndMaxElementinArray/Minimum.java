package MinAndMaxElementinArray;

public class Minimum {
	public static void main(String[] args) {
		int [] arr= {20,45,-94,-23,90,-5,230};
		int min=arr[0];
		System.out.println(search(arr, min));
	}

	static  int search(int [] arr,int min) {
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		return min;
	}
}
