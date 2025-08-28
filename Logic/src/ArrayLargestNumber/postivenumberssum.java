package ArrayLargestNumber;

public class postivenumberssum {
	public static void main(String[] args) {
		int nums[]= {-40,30,23,-94,-90,3,-2};
		int sum=0;
		int count=0;
		for(int i=0;i<=nums.length-1;i++) {
			if(nums[i]>0) {
				sum+=nums[i];
				count++;
			}
		}
		long avg=sum/count;
		System.out.println(avg);
	}

}
