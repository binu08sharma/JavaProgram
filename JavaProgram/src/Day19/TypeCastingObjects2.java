package Day19;
//Cat ct=(Cat)an;


class Animal{}

class Dog extends Animal{}
class Cat extends Animal{}

public class TypeCastingObjects2 {

	public static void main(String[] args) {
		
	//Rule1: Conversion is valid or not
	//The type of ‘d’ and ‘c’ must have some relationship(either parent to child or child to parent
		
		//Animal an=new Animal();
		//Cat ct=(Cat)an; //valid as per rule1
		
		//Dog dg=new Dog();
		//Cat ct=(Cat) dg; //invalid as per Rule1

	//Rule2: Assignment is valid or not
	//‘C’ must be either same or child of ‘A’
		
		//Animal an=new Dog();
		//Cat ct=(Cat) an;  //Valid as per Rule2
		
		//Animal an=new Dog();
		//Cat ct=(Dog) an; //invalid as per Rule2
		
	//Rule3: The underlying object type of ‘d’ must be either same or child of ‘C’
         
		//Animal an=new Dog();
		//Cat ct=(Cat) an; //invalid as per Rule3
		
		//Rule1, Rule2 & Rule3
		Animal an=new Dog();
		Dog dg=(Dog) an; //Rule1-Yes Rule2-yes Rule3-yes
		
		
	}

}
