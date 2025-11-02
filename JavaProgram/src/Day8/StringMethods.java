package Day8;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		 
		//String s="Welcome";
		//String s= new String("Welcome");
		//System.out.println(s);

		//length() - returns length of a string(number of characters)
		String s="Welcome";
		s.length(); //int l=
		System.out.println(s.length()); //7
		System.out.println("welcome".length());
		
		
		//concat() - joining string (multiple strings)
		String s1="welcome";
		String s2="to java";
		String s3="automation";
		
		System.out.println(s1+s2); //welcometo java
		System.out.println(s1.concat(s2)); //welcometo java
		
		System.out.println(s1+" "+s2+" "+s3);  //welcometo javaautomation
		System.out.println(s1.concat(s2).concat(s3)); //welcometo javaautomation
		System.out.println(s1.concat(s2+s3)); //welcometo javaautomation
		
		System.out.println("Welcome"+ "to java"); //welcometo java
		System.out.println("welcome".concat("to java")); //welcometo java
		
		//trim() - remove spaces right and lift side
		s="   welcome   "; //13
		
		System.out.println(s); //print string along with spaces
		System.out.println("before trimming"+ s.length());
		
		System.out.println(s.trim());
		System.out.println("after trinning"+s.trim().length());
		
		//charAt() - returns a character from a string based on index
		//index start from 0
		s="welcome";
		System.out.println(s.charAt(3)); //c
		System.out.println(s.charAt(0)); //w
	
		//contains() - returns true/false 
		//checks string is part of main string or not
		System.out.println(s.contains("wel")); //true
		System.out.println(s.contains("come")); //true
		System.out.println(s.contains("Wel"));  //false - case sensitive
		System.out.println(s.contains("COME")); //false
		System.out.println(s.contains("welme")); //false
		
		//equals(), equalsIgnoreCase() - compare strings
		s1="welcome";
		s2="welcome";
		
		System.out.println(s1==s2); //true
		System.out.println(s1.equals(s2)); //true
		System.out.println(s1.equals("Welcome")); //false - case sensitive
		System.out.println(s1.equalsIgnoreCase("Welcome")); //true
		
		//replace()-replace single/multiple(sequance) of characters in a string
		s="welcome to selenium java selenium python selenium c#";
		System.out.println(s.replace('e', 'X'));  //wXlcomX to sXlXnium java sXlXnium python sXlXnium c#
		System.out.println(s.replace("selenium", "playright"));
		
		//substring()-extract substring from the main string
		//stratign index - 0
		//ending index - 1
		s="selenium";
		System.out.println(s.substring(1,5)); //elen
		System.out.println(s.substring(0,3)); //sel
		
		//toUpperCase()  toLowerCase()
		s="welcome";
		System.out.println(s.toUpperCase()); //WELCOME
		System.out.println(s.toLowerCase()); //welcome
		
		//split - split the string into mulitple parts based on delimeter
		s="abc@gmail.com";
        
		String a[]=s.split("@");  
		System.out.println(Arrays.toString(a)); //[abc, gmail.com]
		
	    System.out.println(a[0]); //abc
	    System.out.println(a[1]); //@gmail.com
	    
	    //ex1
	    String amount="$15,20,55"; //exp 152055
	    
	    System.out.println(amount.replace("$", ""));
	    System.out.println(amount.replace("$", "").replace(",", ""));
	    
	    //ex2
	    s="abc,123@xyz";
	    
	    String arr1[]=s.split(",");
	    System.out.println(Arrays.toString(arr1));  //[abc, 123@xyz]
	    
	    String arr2[]=arr1[1].split("@");
	    System.out.println(Arrays.toString(arr2));
	    
	    System.out.println(arr1[0]);
	    System.out.println(arr2[0]);
	    System.out.println(arr2[1]);
	    
	    //ex3
	    s="abc 123 zyz";
	    String ar[]=s.split(" ");
	    System.out.println(Arrays.toString(ar)); //[abc, 123, zyz]
	    
	    //* % ^ & ( ) - we cannot use as delimeters
	    
	    //ex4
	    String name="John Kenedy";
	    //System.out.println(name.contains("john"));  //false
	    
	    System.out.println(name.replace('J', 'j').contains("john"));  //true
	    System.out.println(name.toLowerCase().contains("john")); //true
		
		
		
	}

}
