package strings;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
		
		//Mutable - can chnage
		int a[] = {20,10,40,50,30};
		System.out.println(Arrays.toString(a));
		Arrays.sort(a); //mutable
		System.out.println(Arrays.toString(a));
		
		//Immutable = cannot chnage
		String s = new String("welcome");
		System.out.println(s); //welcome
		String concatstring = s.concat("to java");
		System.out.println(s); //welcome- immutable - we can chnage
		
		System.out.println(concatstring);  //welcometo java

	}

}
