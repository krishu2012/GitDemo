package strings;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string: ");
		String org_string = sc.next();
		
		String rev = "";
		
		for(int i=org_string.length()-1; i>=0; i--)
		{
			rev = rev + org_string.charAt(i);
		}
		if (org_string.equals(rev))
		{
			System.out.println("String is Palindrome");
		}
		else
		{
			System.out.println("String is not Palindrome");
		}

	}

}
