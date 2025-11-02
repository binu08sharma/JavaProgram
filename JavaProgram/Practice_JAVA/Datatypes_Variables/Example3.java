package Datatypes_Variables;
/*
1.Add another rectangle and calculate both areas and perimeters.
2.Compare which rectangle is bigger.
 */
public class Example3 {

	public static void main(String[] args) {
		
		int length = 10;
        int width = 5;
        int length1=15;
        int width1 = 10;
        
        int area = length * width;
        int perimeter = 2 * (length + width);
        int area1 = length1 * width1;
        int perimeter1 = 2 * (length1 + width1);
        
        System.out.println("Area of rectangle: " + area); //50
        System.out.println("Perimeter of rectangle: " + perimeter); //30
        
        System.out.println("Area of rectangle1: " + area1); //150
        System.out.println("Perimeter of rectangle1: " + perimeter1); //50
 
        //2.Compare which rectangle is bigger
         int x=(area>area1)? area: area1;
         System.out.println("area of rectangle: "+ x);
         
         if(area>area1)
         {
        	 System.out.println("Bigger area: "+ area);
         }
         else
         {
        	 System.out.println("Bigger area1: "+ area1);
         }
         
         int y=(perimeter1>perimeter)? perimeter1 : perimeter;
         System.out.println("perimeter of rectangle: "+ y);
        
         if(perimeter>perimeter1)
         {
        	 System.out.println("Bigger perimeter1: "+ perimeter);
         }
         else
         {
        	 System.out.println("Bigger perimeter : "+ perimeter1);
         }
        
         
        
    }



	}


