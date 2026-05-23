package Methods;

public class Argument {
	
	public static double max(int a,int b,int c) { // parameters
		double m = Math.max(a, Math.max(c, b));
		return m;
	}

	public static void main(String[] args) {
		
		double x = max(5,8,9); // arguments
		System.out.println(x);
	}
	

}
