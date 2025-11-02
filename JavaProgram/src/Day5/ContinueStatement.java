package Day5;

public class ContinueStatement {

	public static void main(String[] args) {
		
		for(int i=1; i<=10; i++)
		{
			if(i==5) //It will never matched it will skip(i==3 || i=5 ||i==9)
			{
				continue;
			}
		    System.out.println(i);
		}

	}

}
