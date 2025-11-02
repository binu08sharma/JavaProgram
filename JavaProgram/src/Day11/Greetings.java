package Day11;

public class Greetings {

	//1.No Para          No return value
	void m1()
	{
		System.out.println("hello..");
	}
	
	//2.No Para          Return value
	String m2()
	{
		return("hello how are you??");
	}
	
	//3.Takes Para      No Return value
	void m3(String name)
	{
		System.out.println("Hello"+name);
	}
	
	//4.Takes Para      Return value
	String m4(String name)
	{
		return("hello"+name);
	}
	
}
