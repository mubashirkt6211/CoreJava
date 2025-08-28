package ArrayListToArray;

import java.util.Comparator;

public class ComparartorClass implements Comparator<Cars>{

	@Override
	public int compare(Cars o1, Cars o2) {
		// TODO Auto-generated method stub
		return o1.getTopspeed()-o2.getTopspeed();
	}

}
