package Datatypes_Variables;
/*
1.Add modulus % operation.
2.Try subtraction, multiplication, and division with other data types like long and short.
3.Print results with explanatory text.
 */
public class Example2 {

	public static void main(String[] args) {
		
	    //int a = 15;
        //float b = 3.5f;
        //double c = 12.75; //using double
        //double result = a + b + c;
	   
		//Using long
		/*long b=35;  
        long c =1275l;
        long result = a + b + c;*/
        
		//Using short 
		short a = 15;
        short b=35;
        short c =1275;
        int  result = a + b + c;
        
        System.out.println("Sum of a, b, and c is: " + result);
        // Additional operations
        /*double subtract = c - b;
        double multiply = a * b;
        double divide = c / a;
        double modulus = a % b;*/
        
        long subtract = c - b;
        long multiply = a * b;
        long divide = c / a;
        long modulus = a % b;
        
        System.out.println("c - b = " + subtract);
        System.out.println("a * b = " + multiply);
        System.out.println("c / a = " + divide);
        System.out.println("a % b = " + modulus);

	}

}
