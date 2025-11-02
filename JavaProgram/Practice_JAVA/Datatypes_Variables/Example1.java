package Datatypes_Variables;
/*
1.Change the values and run again.
2.Add another variable for weight as double.
3.Print all details in one sentence like:
"Divyang is 25 years old, 5.9 feet tall, male, and not a student."
 */

public class Example1 {

	public static void main(String[] args) {
	
		String name = "Divyang";
        int age = 25;
        float height = 5.9f;
        char gender = 'M';
        double weight = 75.25;
        boolean isStudent = false;
 
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " feet");
        System.out.println("Gender: " + gender);
        System.out.println("Weight: " + weight);
        System.out.println("Is Student: " + isStudent);
       
		System.out.println("Divyang is 25 years old, 5.9 feet tall, male, and not a student.");
		System.out.println(name+" "+ "is"+ " "+age+ "years old,"+ height+ "feet tall, male, and not a student.");

		System.out.println(name + " is " + age + " years old, " + height + " feet tall, "
                + (gender == 'M' ? "male" : "female") + ", and "
                + (isStudent ? "a student" : "not a student") + ", weighing " + weight + " kg.");

		
	}

}
