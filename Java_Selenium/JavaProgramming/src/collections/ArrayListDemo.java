package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration
		ArrayList myList = new ArrayList();
		//List myList = new ArrayList();
		//ArrayList <Integer>myList = new ArrayList<Integer>();
		
		
		//Adding data into arraylist
		myList.add(100);
		myList.add(10.5);
		myList.add("welcome");
		myList.add('A');
		myList.add(true);
		myList.add(100);
		myList.add(null);
		myList.add(null);
		myList.add("Krishna1");
		myList.add("Krishna2");
		myList.add("Krishna3");
		myList.add("Krishna4");
		myList.add("Krishna5");
		
		//Size of an arraylist;
		System.out.println("Size of an arrayList: "+myList.size());//8
		//printing arraylist
		System.out.println("Printing data from arrayList: "+myList); //[100, 10.5, welcome, A, true, 100, null, null]
		
		//Remove element from arrayList
		myList.remove(5); //here 5 in index of element
		System.out.println("After removing: "+myList); //[100, 10.5, welcome, A, true, null, null]
		
		//Insert element in the arrayList
		myList.add(2,"java");
		System.out.println("After insertion: "+myList); //[100, 10.5, java, welcome, A, true, null, null]
		
		//Modify element in the arrayList
		myList.set(2,"Python");
		System.out.println("After replacing: "+myList); //[100, 10.5, Python, welcome, A, true, null, null]
		
		//Access specific element from arraylist
		System.out.println(myList.get(3)); //here 3 is index //welcome
		
		//Reading all the elements from arraylist
		
		//1) Using normal for loop
		/*for (int i=0; i<myList.size(); i++)
		{
			System.out.println(myList.get(i));
		}
*/
		//2) Using for.. each loop
		
		/*for (Object x:myList)
		{
			System.out.println(x);
		}*/
		
		//3) Using iterator
		Iterator it = myList.iterator();
		
		//System.out.println(it.next()); // will print only first element
		
		/*while (it.hasNext()) //hasNext is used here to print the next element one by one
		{
			System.out.println(it.next());
		}*/
		
		//checking arraylist is empty or not
		System.out.println(myList.isEmpty());
		
		//remove all the elements from array list
		ArrayList myList2 = new ArrayList();
		myList2.add(100);
		myList2.add("welcome");
		
		myList.removeAll(myList2);
		System.out.println("After removing multiple elements: "+myList); //[10.5, Python, A, true, null, null]
		
		//remove all the elements/clear
		myList.clear();
		System.out.println("Is arraylist empty? "+myList.isEmpty()); //true
		
	}

}
