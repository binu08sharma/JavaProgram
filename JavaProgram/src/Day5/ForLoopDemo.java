package Day5;

public class ForLoopDemo {

	public static void main(String[] args) {
		
		//Example1: 1....10 numbers
		/*for(int i=1; i<=10; i++)
		{
			System.out.println(i);
		}*/

		//Example2: 1...10 even numbers
		/*for(int i=2; i<=10; i+=2)
		{
			System.out.println(i);
		}*/
		
		//Example3: 1....10 
		/*1 odd
		 2 even
		 3 odd
		 4 even
		 10 even
		 */
		
		/*for(int i=1;i<=10; i++)
		{
			if(i%2==0)
			{
				System.out.println(i + "even");
			}
			else
			{
				System.out.println(i + "Odd");
			}*/
		
		//Example 4: 10....1 desc
		for(int i=10;i>0;i--)
		{
			System.out.println(i);
		}
		
			
	}

}
