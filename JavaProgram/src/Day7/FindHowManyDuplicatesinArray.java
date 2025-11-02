package Day7;

public class FindHowManyDuplicatesinArray {

	public static void main(String[] args) {
		
		int a[]= {100,200,100,300,100,400,100,200};
		int num=300;
		int count=0;
		
		for(int value:a)
		{
			if(value==num)
			{
				count++; //1 2 3 
			}			
		}
        System.out.println(count);
	}

}
