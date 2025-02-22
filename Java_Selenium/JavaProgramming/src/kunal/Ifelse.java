package kunal;

public class Ifelse {

	public static void main(String[] args) {
		
		int salary = 25400;
//		if (salary>2000)
//		{
//			salary = salary+2000;
//		}
//		else
//		{
//			salary = salary+1000;
//		}
		
		// multiple If-else
		
		if (salary > 10000)
		{
			salary += 2000;
		}
		else if (salary > 20000)
		{
			salary += 30000;
		}
		else
		{
			salary += 1000;
		}
		
		System.out.println(salary);

	}

}
