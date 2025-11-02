package Day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration
		ArrayList mylist=new ArrayList(); // Hetorgenous
		//List mylist=new ArrayList();
		//ArrayList <String>mylist=new ArrayList<String>(); - Homogeanous
		//ArrayList <Employee>mylist=new ArrayList<Employee>();
		
		//Adding data into arraylist
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
		//Size of arraylist
		System.out.println("Size of arraylist:"+ mylist.size()); //8
		
		//Printing arraylist
		System.out.println("Printing data from arraylist:"+mylist); //data [100, 10.5, welcome, A, true, 100, null, null]
		
		//Remove element from arraylist
		System.out.println(mylist.remove(5));
		System.out.println("After removing:"+mylist);
		
		//Insert element in the arraylist
	    mylist.add(2,"java");
	    System.out.println("After insertion:"+ mylist); //[100, 10.5, java, welcome, A, true, null, null]
		
		//Modifying element in the arrylist(modify/replace/change)
	    mylist.set(2,"Python");
	    System.out.println("After modifing:"+ mylist); //[100, 10.5, Python, welcome, A, true, null, null]
	    
	    //Access specific element from arraylist
	    System.out.println(mylist.get(3)); //here 3 is index //welcome
	    
	    //Reading all the elements from arraylist
	    
	    //Using normal For Loop
	   /* for(int i=0; i<mylist.size(); i++)
	    {
	    	System.out.println(mylist.get(i));
	    }*/
	    
	    //Using For Each Loop or Enchanced For Loop
	    /*for(Object x:mylist) 
	    {
	    	System.out.println(x);
	    }*/
	    
	    //Using iterator
	    Iterator it=mylist.iterator();
	    
	    //System.out.println(it.next()); - It will print the 1st only 
	    
	    /*while(it.hasNext()) 
	    {
	    	System.out.println(it.next());
	    }*/
	    
	    //Checking arraylist empty or not
	    System.out.println("Is arraylist empty?" + mylist.isEmpty());
	    
	    //Remove all the elements from the arraylist
	    ArrayList mylist2=new ArrayList();
	    mylist2.add(100);
	    mylist2.add("welcome");
  	    
	    mylist.removeAll(mylist2);
	    System.out.println("After removing multiple elements:"+ mylist); //[10.5, Python, A, true, null, null]
	    
	    //Remove all the element/clear
	    mylist.clear();
	    System.out.println("Is arraylist empty?" + mylist.isEmpty()); //true
	    
		}

}
