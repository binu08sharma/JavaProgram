package Day19;

class Parent
{
	String name="John";
	
	void m1()
	{
		System.out.println("this is m1 from Parent..");
	}
}
class Child extends Parent
{
	int id=101;
	
	void m2()
	{
		System.out.println("this is m2 from Child..");
	}
}

public class TypeCastingObjects1 {

	public static void main(String[] args) {
		
	/*Child c=new Child();
	System.out.println(c.name); //Parent
	c.m1();
	System.out.println(c.id);   //Child
	c.m2(); //Child
*/
		
	/*Parent p=new child(); //upcasting
	System.out.println(p.name); //Parent
	//p.m1(); //Parent
	
	//System.out.println(c.id); //Child we cannot access
	//c.m2(); //Child
	*/
	
	//Downcasting
	/*Parent p=new Parent();
	Child c=(Child) p;
	
	System.out.println(c.name);
	System.out.println(c.id);
	c.m1();
	c.m2();
	*/
		
	}

}
