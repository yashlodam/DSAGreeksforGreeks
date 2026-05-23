package StringsInJava;


public class StringBasic {

	public static void main(String[] args) {
		
//		char[] arr = {'p','r','i','y','a'};
//		for(char ch :arr) {
//			System.out.println(ch);
//		}
		
		//Count vowels in the strings
		
		String str = "yashioucekkxkkfjf";
		int count = 0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u') {
				count++;
			}
		}
		System.out.println("The number of vowels present in the string are :"+count);
		
		
		
		
		
		
		
	}

}
