package CountNumber;

public class oddevencount {
public static void main(String[] args) {
	int num=12345;
	int evencount= 0;
	int oddcount=0;
	
	while(num>0) {
		int temp=num%10;//fisrt we need to get each element on by one so we can modules operator to get the last value eg=12345%10=5 it store in temp 
		//then temp variable is cheked whether is odd or even when its odd the even count will increment 
		if(temp%2==0) {
			evencount++;
			
		}else {
			oddcount++;
		}
		num=num/10;
	}
	System.out.println("even number count  is : "+evencount);
	System.out.println("odd number count  is : "+oddcount);
}
}
