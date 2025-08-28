package MinAndMaxElementinArray;

public class Maximum {
	public static void main(String[] args) {
		int [] arr= {20,40,-90,43,70,230,934};
		int max=arr[0];
		System.out.println(search(arr, max));
	}

	static int search(int [] arr,int max) {
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
	}
	
}
