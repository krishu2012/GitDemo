package strings;

public class StringVsStringBuilderVsStringBuffer {

	public static void main(String[] args) {

		//String - Immutable
		/*String s = "welcome";
		s.concat("to java");
		System.out.println(s); //immutable, cannot  change original value
		*/
		
		//StringBuffer - Mutable
		
		/*StringBuffer s = new StringBuffer("Welcome");
		s.append("to java");
		System.out.println(s); //Welcometo java //Mutable, we can change original value
		*/
		
		//StringBuilder
		
		StringBuilder s = new StringBuilder("welcome");
		s.append("to java");
		System.out.println(s);  //Welcometo java //Mutable, we can change original value
		
		

	}

}
