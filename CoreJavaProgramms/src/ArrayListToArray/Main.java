package ArrayListToArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		
		
		Cars c1=new Cars("bmw", "m5", 350);
		Cars c2=new Cars("benz", "eclass", 250);
		Cars c3=new Cars("lamborgini", "hurgan", 280);
		Cars c4=new Cars("buggatti", "chirron", 400);
		
		// convert arraylist to array
		 Cars[] carArray=new Cars[4];
		 carArray[0]=c1;
		 carArray[1]=c2;
		 carArray[2]=c3;
		 carArray[3]=c4;
		 
		 Arrays.sort(carArray);
		 
		 for(Cars j:carArray) {
			 System.out.println(j);
		 }
		 
		 List<Cars> li=new ArrayList<Cars>();
		li.add(c1);
		li.add(c2);
		li.add(c3);
		li.add(c4);

		
	System.out.println("Befoe");
		for(Cars j:li) {
			System.out.println(j);
		}
		
		ComparartorClass cc=new ComparartorClass();
		Collections.sort(li,cc);
		
	System.out.println("After");
		
		for(Cars j:li) {
			System.out.println(j);
		}

	}

}
