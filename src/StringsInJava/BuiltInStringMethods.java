package StringsInJava;

public class BuiltInStringMethods {

	public static void main(String[] args) {
		// String built in methods
		
		String s = "Arpit Bansalaa";
		
		String a = "Harshita";
		
		System.out.println(s.indexOf('B'));
		System.out.println(s.indexOf('a'));//it return the first index of occurence;
		System.out.println(s.lastIndexOf('y'));// it return -1 if char not present;
		
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase());
		System.out.println(s.startsWith("Ar"));
		
		if(s.contains("arsh")) System.out.println("Happy");
		
	     System.out.println(s.concat(a));
	     System.out.println(s.compareTo(a)); // it compare lexigraphically
		 
	     String p = "yash";
	     String q = "kaveri";
	     
	     System.out.println(p.compareTo(q));
		

	}

}
