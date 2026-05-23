package StringsInJava;

public class StringBuilders {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("yash");
		
		//Reverse strings 
		int i=0,j=sb.length()-1;
		
		while(i<=j) {
			char temp = sb.charAt(i);
			sb.setCharAt(i, sb.charAt(j));
			sb.setCharAt(j, temp);
			i++;
			j--;
			
		}
		
		
		
		
		System.out.println(sb);
		
		

	}

}
