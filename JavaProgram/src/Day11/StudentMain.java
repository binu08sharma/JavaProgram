package Day11;

public class StudentMain {

	public static void main(String[] args) {
		
      //Student stu=new Student();
      
      //1. Using object reference variables
      /*stu.sid=101;
      stu.sname="John";
      stu.grad='A';
      */
      
      //2.using method
      //stu.setStudentData(101, "David", 'A');
      //stu.printStudentData();
      
      //3 using Constructor
		Student stu=new Student(101,"David", 'A');
        stu.printStudentData();
		
	}

}
