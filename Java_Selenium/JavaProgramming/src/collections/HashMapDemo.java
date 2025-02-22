package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		//Declaration
		//HashMap hm = new HashMap();
		//Map hm = new HashMap();
		
		
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		
		
		//Adding pairs
		
		hm.put(101, "John");
		hm.put(102, "Scott");
		hm.put(103, "Mary");
		hm.put(104, "Scott");
		hm.put(102, "David");
		
		System.out.println(hm); ///{101=John, 102=David, 103=Mary, 104=Scott}
		
		System.out.println("Size of hashmap: "+hm.size()); //Size of hashmap: 4
		
		//remove pair
		hm.remove(103); // 103 is key
		System.out.println("After removing pair: "+hm); //After removing pair: {101=John, 102=David, 104=Scott}
		
		//access value of the key
		System.out.println(hm.get(102)); //102 is key //David

		
		//get all the keys from hashmap
		System.out.println(hm.keySet()); //[101, 102, 104]
		System.out.println(hm.values()); //[John, David, Scott]
		System.out.println(hm.entrySet()); //[101=John, 102=David, 104=Scott]
		
		//reading data from hashmap
		
		//Using for..each 
		
		/*for (int k:hm.keySet())
		{
			System.out.println(k+"      "+hm.get(k));
		}
		*/
		
		//Using iterator
		
		Iterator<Entry<Integer, String>> it = hm.entrySet().iterator();
		
		while (it.hasNext())
		{
			Entry<Integer, String> entry = it.next();
			System.out.println(entry.getKey()+"      "+entry.getValue());
		}
		
		hm.clear();
		System.out.println(hm.isEmpty());
		 
	}

}
