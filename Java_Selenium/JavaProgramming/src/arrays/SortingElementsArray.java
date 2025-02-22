package arrays;

import java.util.Arrays;

public class SortingElementsArray {

	public static void main(String[] args) {
		
		int a[] = {100,600,200,500,400};
		
		System.out.println("Before sorting: ");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a); //sort elements in array
		System.out.println("Before sorting: ");
		System.out.println(Arrays.toString(a));
		
		/*for(int value:a)
		{
			System.out.println(value);
		}
*/
	}

}
