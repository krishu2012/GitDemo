package arrays;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		
		//int num=20; //hard coded value
		
		Scanner sc = new Scanner(System.in);
	/*	System.out.println("Enter the num: ");
		int num = sc.nextInt();
		
		System.out.println("Given number is: "+num);
	*/
		
	/*	System.out.println("Enter decimal number:");
		double num =	sc.nextDouble();
		System.out.println(num);
	*/
		System.out.println("Enter your city:");
		String city = sc.next();
		System.out.println("Your city is: "+city);
	}

}
