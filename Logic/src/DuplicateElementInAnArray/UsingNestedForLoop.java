package DuplicateElementInAnArray;

public class UsingNestedForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] num= {3,5,2,1,8,7,4,3,2,1};
		for(int i=0;i<num.length;i++) {
			for(int j=i+1;j<num.length;j++) {
				if(num[i]==num[j]) {
					System.out.println(num[i]);
				}
			}
		}

	}

}
