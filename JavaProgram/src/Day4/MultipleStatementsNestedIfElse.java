package Day4;
//Nested if else
public class MultipleStatementsNestedIfElse {

	public static void main(String[] args) {
		
		/*if(false)
		{
			System.out.println(1);
		}
		else
		{
			System.out.println(2);
		}
		*/
		/*if(1==1)
		{
			System.out.println(1);
		}
		else
		{
			System.out.println(2);
		}*/
		String weather ="Shiny";
		int temp=30;
		if(weather=="rainy") //when it is true then only it will go in inner box
		{
		  if(temp>0)
		  {
			  System.out.println("bring an umbrella");
		  }
		  else
		  {
			  System.out.println("Sunglasses");
		  }
	    }
	   else 
		  {
			  System.out.println("Go with the flow");
		  }  
		
	}

}
