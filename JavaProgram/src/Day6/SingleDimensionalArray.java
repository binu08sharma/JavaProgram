package Day6;
/*
1) Declare an array
2) Add values into array
3) Find length of an array
4) Read single value from an array
5) read multiple values from an array
*/
public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		//declaring array
		
		//Approach 1 - You don't want to add the more values in future(fixed)
		/*int a[]=new int[5]; //declaration 
		int []a=new int[5];
		
		
		a[0]=100;  //Adding values
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		*/
		
		//Approach 2 -If we how many values we stores and exact how many number we store(dynamic)
		int a[]= {100,200,300,400,500};
		
		//find length of an array
		System.out.println("Length of an array:"+ a.length);
		
		//read single value from an array
		System.out.println(a[4]);  //here 4 is index
		
		//reading all the values from array
		
		//Normal for loop
		/*for(int i=0;i<a.length;i++)  //i<=4  i<5  i<=a.length-1  i<a.length 
		{
			System.out.println(a[i]);  //100 200 300 400 500
		}*/
		
		//Enhanced for loop/ For..each loop
        for(int x:a)
        {
        	System.out.println(x);
        }
	}

}
