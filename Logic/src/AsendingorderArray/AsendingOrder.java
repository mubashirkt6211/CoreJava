package AsendingorderArray;

public class AsendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] numbers= {4,8,9,5,2,6,1};
		for(int i=0;i<numbers.length-1;i++) {
			for(int j=0;j<numbers.length-1-i;j++) {
				if(numbers[j]>numbers[j+1]) {
					int temp=numbers[j];
					numbers[j]=numbers[j+1];
					numbers[j+1]=temp;
				}
			}
		}
		
		for(int num:numbers) {
			System.out.println(num +" ");
		}

	}

}
