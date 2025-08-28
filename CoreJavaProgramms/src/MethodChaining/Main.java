package MethodChaining;

public class Main {
public static void main(String[] args) {
		
		// method chaining = 	the technique of calling multiple methods on the same object in a single line of code.
		String name = "      mubashir";
		//name = name.concat(" mubashir   ");
		//name = name.toUpperCase();
		//name = name.trim();
		
		name = name.concat("kt").toUpperCase().trim();
		System.out.println(name);
			
	}
}
