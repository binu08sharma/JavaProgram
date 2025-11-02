package Day3;

public class AssiSwapping2Numbers {

	public static void main(String[] args) {
		
		int a=10, b=20;
  		/*System.out.println("before swapping:"+ a+ " "+ b);

		//a=a+10;
		//b=b-10;
		a=a+b; //10+20=30
		b=a-b; //30-10=20
		a=a-b; //30-20=10
		System.out.println("after swapping:"+a +" "+ b);
        */
		
		//ex1
		/*System.out.println("before swapping:"+ a+ " "+ b);
	    int t=a;
	    a=b;
	    b=t;
	*/
		
		//ex2
		/*a=a+b; //10+20=30
		b=a-b; //30-20=10
		a=a-b; //30-20=10		
		*/
	
	   //ex3
		/*a=a*b; //10*20=200
		b=a/b; //200/20=10
		a=a/b; //200/10=10
		*/
		
		//ex4
		b=a+b-(a=b);
		System.out.println("after swapping:"+ a+ " "+ b);
	
	}

}
