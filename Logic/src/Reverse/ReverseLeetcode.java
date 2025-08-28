package Reverse;

public class ReverseLeetcode {
	
	public static String reverse(String str) {
		
		char[] strchar =str.toCharArray();
		
		int left=0;
		int righr=strchar.length-1;
		
		
		while(left<righr) {
			
			char temp= strchar[left];
			strchar[left]=strchar[righr];
			strchar[righr]=temp;
			
			left++;
			righr--;
		}
		
		return new String(strchar);
	}
	
	public static void main(String[] args) {
		String orginal="mubashir";
		String reverse=reverse(orginal);
		System.out.println(orginal);
		System.out.println(reverse);
	}

}
