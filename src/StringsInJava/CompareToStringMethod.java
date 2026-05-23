package StringsInJava;

public class CompareToStringMethod {

	public static void main(String[] args) {
		
		String a = "harshitam";
		String b = "harsh";
		
		System.out.println(Compare(a,b));
	}

	private static int Compare(String a, String b) {
		int j = b.length();
		for(int i=0;i<a.length();i++) {
			int c = (int) a.charAt(i);
			int d = (int) b.charAt(i);
			
			if(j<a.length()) {
				return a.length()-j;
			}
			else if(c<d) {
				return d-c;
			}
			else if(c==d) {
				continue;
			}
			else {
				return c-d;
			}
			
			
		}
		
		return -1;
		
	}

}
