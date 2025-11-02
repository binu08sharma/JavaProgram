package Day7;

import java.util.Arrays;

public class SortingElementsinArray {

	public static void main(String[] args) {
		
		int a[]= {100,600,200,400,500};

		System.out.println("Before sorting");
	    System.out.println(Arrays.toString(a)); //[100, 600, 200, 400, 500]
		/*for(int value:a)
		{
			System.out.println(value);
		}*/
		
	    Arrays.sort(a);  //sort element in array
	    System.out.println("After sorting");
	    System.out.println(Arrays.toString(a)); //[100, 200, 400, 500, 600]
		
	}

}
