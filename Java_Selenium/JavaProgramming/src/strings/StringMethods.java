package strings;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		
		//String s = "welcome";
		//String s = new String("welcome");
		
		//System.out.println(s);
		
		
		
		//length() -returns length of a string(number of characters)
		String s = "welcome";
		int l = s.length();
		s.length();
		System.out.println(l); //7
		System.out.println(s.length()); //7
		System.out.println("welcome".length()); //7
		
		//concat() - joining strings
		String s1 = "welcome";
		String s2 = "to java";
		String s3 = "automation";
		
		System.out.println(s1+s2); // welcometo java
		s1.concat(s2);
		
		System.out.println(s1.concat(s2)); //welcometo java
		System.out.println(s1.concat(s2).concat(s3)); //welcometo javaautomation
		System.out.println(s1.concat(s2+s3));
		
		System.out.println("welcome"+"to java");
		System.out.println("welcome".concat("to java"));
		
		
		//trim() - remove spaces right and left side
		s="   welcome    ";
		
		System.out.println("Before trimming: "+s.length()); //14
		System.out.println(s.trim());
		System.out.println("After trimming: "+s.trim().length());
		
		//charAt() - returns character from a string based on index
		//index starts from 0
		s = "welcome";
		System.out.println(s.charAt(3)); //C
		System.out.println(s.charAt(0)); //w
		
		//contains() - returns true/false
		//checks strig
		System.out.println(s.contains("wel")); //true
		System.out.println(s.contains("come")); //true
		System.out.println(s.contains("Wel")); //false
		System.out.println(s.contains("COME")); //false
		System.out.println(s.contains("welme")); //false
		
		
		//equals(), equalsIgnoreCase() - compare strings
				s1 = "welcome";
				s2 = "welcome";
				System.out.println(s1==s2); //true
				System.out.println(s1.equals(s2)); //true
				System.out.println(s1.equals("Welcome")); //false
		
		//replace() - replace single/multiple(sequence) of characters in a string
		s= "welcome to selenium java selenium python selenium c#";
		System.out.println(s.replace('e', 'X')); //wXlcomX to sXlXnium java slXnium python sXlXnium c#
		System.out.println(s.replace("selenium", "playwright"));
		
		//Substring() -  extract substring from the main string
		//starting index- 0
		//ending index - 1
		
		s = "selenium";
		System.out.println(s.substring(1,5)); //elen
		System.out.println(s.substring(0,3)); //sel
		
		//toUpperCase()   toLowerCase()
		s="Welcome";
		System.out.println(s.toUpperCase()); //WELCOME
		System.out.println(s.toLowerCase()); //welcome
		
		
		//split() - split the string into multiple parts based on thr delimeter
		
		s= "abc@gmail.com";
		
		String a[] = s.split("@");
		System.out.println(a[0]); //abc
		System.out.println(a[1]); //gmail.com
		
		System.out.println(Arrays.toString(a)); //[abc, gmail.com]
		
		//ex1
		String amount = "$15,20,55"; //exp: 152055
		
		System.out.println(amount.replace("$", "")); //15,20,55
		System.out.println(amount.replace("$", "").replace(",", "")); //152055
		
		//ex2
		s="abc,123@xyz";  //abc 123 xyz
		
		String arr1[] = s.split(",");
		System.out.println(Arrays.toString(arr1)); //[abc, 123@xyz]
		
		String arr2[] = arr1[1].split("@");
		System.out.println(Arrays.toString(arr2)); //[123, xyz]
		
		System.out.println(arr1[0]); //abc
		System.out.println(arr2[0]); //123
		System.out.println(arr2[1]); //xyz
		
		
		//ex3
		s= "abc 123";
		String ar[] = s.split(" ");
		System.out.println(Arrays.toString(ar)); //[abc, 123]
		
		//ex4
		String name = "John Kenedy";
		//System.out.println(name.contains("john")); //false
		
		System.out.println(name.replace('J', 'j').contains("john")); //true
		
		System.out.println(name.toLowerCase().contains("john")); //true
		
		
	}

}
