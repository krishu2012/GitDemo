package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		//Declaration
		HashSet mySet = new HashSet();
		//Set mySet = new HashSet();		
		//HashSet <String>mySet = new HashSet<String>();
		
		//adding elements in to hashset
		mySet.add(100);
		mySet.add(10.5);
		mySet.add("welcome");
		mySet.add(true);
		mySet.add('A');
		mySet.add(100);
		mySet.add(null);
		mySet.add(null);
		
		//Printing hashset
		System.out.println(mySet); //[null, A, 100, 10.5, welcome, true]
		
		//size of hashset
		System.out.println("Size of hashSet: "+mySet.size()); //Size of hashSet: 6
		
		//Removing element 
		mySet.remove(10.5);  //10.5 is value (not an index)
		System.out.println("After removing "+mySet); //[null, A, 100, welcome, true]
		
		//Inserting element - Not possible
		//Access specific element - Not possible
		
		//Convert Hashset --> ArrayList
		ArrayList al = new ArrayList(mySet);
		System.out.println(al); //[null, A, 100, welcome, true]
		System.out.println(al.get(2));
		
		
		//Read all the elements using for..each
		/*for (Object x:mySet)
		{
			System.out.println(x);
		}
		*/
		
		
		//Using iterator
		
		Iterator <Object> it = mySet.iterator();
		while (it.hasNext())
		{
			System.out.println(it.next());
		}
		
		//clearing all the elements in hashset
		mySet.clear();
		System.out.println(mySet.isEmpty());
		
		
		
		
	}

}
