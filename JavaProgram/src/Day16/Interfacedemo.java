package Day16;

interface Shape
{
	int Length=10;  //final & static
	int width=20;   //final static
	
	void circle(); //abstract method
	
	default void square()
	{
	System.out.println("this is square - default method");	
	}
	
	static void rectangle()
	{
		System.out.println("this is rectangle - static method");
	}
}


public class Interfacedemo implements Shape{
	
	public void circle() 
	{
		System.out.println("this is circle - abstract method..");
	}
    void triangle()
    {
    	System.out.println("this is triangle..");
    }
    int x=100,y=200;
    
	public static void main(String[] args) {
		
		//Scenario1
		Interfacedemo idobj=new Interfacedemo();
		idobj.circle();
		idobj.square();
		Shape.rectangle(); //static method can directly access from interface
		idobj.triangle();
		System.out.println(idobj.x+idobj.y);
		
		//Scenario2
		/*Shape sh=new Interfacedemo();
		sh.circle(); //abstract
		sh.square(); //default
		
		Shape.rectangle(); //static method can directly access from interface
		*/
		
		//sh.triangle(); //we cannot access
		
		System.out.println(Shape.Length * Shape.width);
	
	}

}
