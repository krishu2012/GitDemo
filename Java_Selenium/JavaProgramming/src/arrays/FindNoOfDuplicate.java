package arrays;

public class FindNoOfDuplicate {

	public static void main(String[] args) {
		
		int a[]  = {10,20,20,30,30,30, 40};
		int num = 20;
		int count = 0;
		
		for (int i = 0; i<a.length; i++)
		{
			if (a[i] == num)
			{
				count++;
			}
		}
		System.out.println(count);
		

	}

}
