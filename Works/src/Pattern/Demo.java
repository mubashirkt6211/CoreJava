package Pattern;

public class Demo {
public static void main(String[] args) {
	int row=5;
	for(int i=1;i<=row;i++) {
//		System.out.print("-");
		for(int j=1;j<=row-i;j++) {
			System.out.print(" ");
		}
		for(int j=i;j>=1;j--) {
			System.out.print(j);
	}
		System.out.println();
	}
}
}
