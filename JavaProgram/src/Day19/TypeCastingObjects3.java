package Day19;

//A b=(C) d;
public class TypeCastingObjects3 {

	public static void main(String[] args) {
		
		//ex-1
		//Object o=new String("welcome");
		//StringBuffer sb=(StringBuffer) o; //Rule1-yes Rule2-yes Rule3-failed
		
		//ex-2
		//String s=new String("welcome");
		//StringBuffer sb=(StringBuffer) s; //Rule1-failed
	
	   //ex-3
	   //Object o=new String("welcome");
   	   //StringBuffer sb=(StringBuffer) o; //Rule1-yes Rule2-yes Rule3-Failed
		
		//ex-4
		//Object o=new String("welcome");
		//StringBuffer sb=(String) o; //Rule1- yes Rule2-failed
	
	   //ex-5
		//String s=new String("welcome");
		//StringBuffer sb=(String) s; //Rule1 -passed Rule2-failed
		
		//ex-6
		//Object o=new String("welcome");
		//StringBuffer sb=(StringBuffer) o; //Rule1- passed Rule2-Passed Rule3-Failed
		
		//ex-7
		Object o=new String("welcome");
		String s=(String) o; //Rule1- passed  Rule2 - passed  Rule3-passed
		System.out.println(s);
		
		
	}

}
