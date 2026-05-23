package Recursion;

public class StringR {

	public static void main(String[] args) {
		
		String a = "yash";
				
		
		System.out.println(Rev(a));

	}

	private static String Rev(String a) {
	    
		if(a==null || a.length()<=1) {
			return a;
		}
		
		return Rev(a.substring(1)) + a.charAt(0);
			
	}

}
