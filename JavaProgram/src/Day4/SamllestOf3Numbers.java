package Day4;
/*
a<b and a<c --->a is largest
b<a and b<c ----->b is largest
c<a and c<b ----->C is largest
*/
public class SamllestOf3Numbers {

	public static void main(String[] args) {
		
		int a=10, b=20, c=0;
				
		if(a<b && a<c) 
		{
			System.out.println("a is smallest:"+a);
		}
		else if(b<a && b<c)
		{
			System.out.println("b is smallest:"+b);
		}
		else
		{
			System.out.println("c is smallest:"+c);
		}
	}

}
