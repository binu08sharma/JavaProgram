package Day13;

public class ThisKeyword {

	int x,y;  //class variables/instance variables
	
	/*ThisKeyword(int a, int b) // a and b are local variables
	{
		this.x=x;
		this.y=y;
	}*/
	
	void setData(int x, int y)  //(int a, int y)
	{
	    this.x=x;	           //x=a;
		this.y=y;              //y=b;
	}
	
	void display()
	{
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main(String[] args) {  //local variables
	
		//ThisKeyword th=new ThisKeyword(100,200);
		
		ThisKeyword th=new ThisKeyword();
		th.setData(100, 200);
		th.display();
		
		
		

	}

}
