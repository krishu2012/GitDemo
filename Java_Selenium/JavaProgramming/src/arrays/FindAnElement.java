package arrays;

public class FindAnElement {
	
	public static void main(String[] args)
	{
		int a[] = {10,20,30,40,50};
		int se = 300;
		boolean status = false;
		
		for (int i = 0; i<a.length-1; i++)
		{
			if(a[i] == se)
			{
				System.out.println("Element found");
				status = true;
				break;
			}
		}
		if (status == false)
		{
			System.out.println("Element not found");
		}
	}
}
