package Day2;

public class VariablesDemo {

	public static void main(String[] args) {
		  
		//int a;      //declaration
		//a=100;      //assignment
		
		/*int a=100; //declaration+assignment
		System.out.println(a); //100
		
		a=200;
		System.out.println(a); //200
		*/
        
		
		//Approch1 - if variables belongs to different data types(string, float, int)
		/*int a=100;
		int b=200;
		int c=300;
		*/
		
		//Approach2  - if all the variables are belongs to the same data types
		/*int a,b,c;
		a=100;
		b=200;
		c=300;
	    */
		
		//Approach3 - if all the variables are belongs to the same data types
		int a=100,b=200, c=300;
		
		System.out.println("the value of a is:"+a); //concatination means it will print the value 
		System.out.println("the value of b is:"+b);
		System.out.println("the value of c is:"+c);
		
		System.out.println(a+" "+b+" "+ c); //100 200 300
		
	}

}
