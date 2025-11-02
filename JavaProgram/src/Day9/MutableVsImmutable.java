package Day9;

public class MutableVsImmutable {

	public static void main(String[] args) {
		
		//mutable - can change
		/*int a[]= {20,10,40,50,30};
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		*/
		
		//immutable - cannot change
		String s=new String("welcome"); //welcome
		System.out.println(s);
		String concatstring=s.concat("to java");
		System.out.println(s); //welcome - immutable - we cannot change
		System.out.println(concatstring);

	}

}
