package string;

public class Example2 {

	public static void main(String[] args) {
		String s1="Nisha";
		String s2="nisha";
		
		System.out.println(s1.equals(s2));      //case sensitive
		System.out.println(s1.equalsIgnoreCase(s2));   //case insensitive
		
		s1=s1.toLowerCase();
		System.out.println(s1);
		
		
		
	}
}
