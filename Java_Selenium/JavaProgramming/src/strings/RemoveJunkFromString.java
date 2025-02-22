package strings;

public class RemoveJunkFromString {

	public static void main(String[] args) {
		
		String s = "!@#$%^^^%%:< krishna Mohan 01234567";
		

		s=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s); //krishnaMohan01234567
				

	}

}
