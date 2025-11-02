package Day15;
//hierarchy inheritance
class Bank
{
	double roi() //we should not change declaration/defination even the parameter should not change
	{
		return 0;   //implementation/body of the method
	}
}

class ICICI extends Bank
{
	double roi() 
	{
		return 10.5;
	}
}
class SBI extends Bank
{
	double roi() 
	{
		return 11.5;
	}
}



public class OverridingDemo {

	public static void main(String[] args) {
		
       ICICI ic = new ICICI();
       System.out.println(ic.roi());
       
       SBI sb=new SBI();
       System.out.println(sb.roi());
	}

}
