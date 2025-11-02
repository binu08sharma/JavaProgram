package Day20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		//Declartion
		
		HashSet myset=new HashSet();
        //Set myset=new HashSet();
		//HashSet <String>myset=new HashSet <String>();
	    
		//adding elements into hashSet
		myset.add(100);
		myset.add(10.5);
		myset.add("welcome");
		myset.add(true);
		myset.add('A');
		myset.add(100);
		myset.add(null);
		myset.add(null);
		
		//Printing HashSet
		System.out.println(myset); //[null, A, 100, 10.5, welcome, true]
		
		//Size of Hashset
		System.out.println("Size of hashset:"+ myset.size());
						
		//Removing element
		myset.remove(10.5); //10.5 is value (not an index)
		System.out.println("After removing:"+myset);
		
		//Inserting element - Not possible
		//Access specific element - Not possible
		
		//Convert HashSet--->ArrayList
		ArrayList al=new ArrayList(myset);
		System.out.println(al); //[null, A, 100, welcome, true]
		System.out.println(al.get(2));
		
		//Read all the elements using..each loop(Enchanced loop)
		/*for(Object x:myset) 
		{
			System.out.println(x);
		}*/
		
		//Using iterator
		Iterator <Object> it=myset.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		//Clearing all the elements in hashset
		myset.clear();
		System.out.println(myset.isEmpty()); //true
		
	
	
	}

}
