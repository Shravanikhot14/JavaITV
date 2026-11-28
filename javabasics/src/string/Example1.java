package string;

public class Example1 {

	public static void main(String[] args) {
		
		String s1="Ravi";
		String s2="Ravi";
		
		if(s1==s2)
			System.out.println("equal");
		
		String s3=new String("Nisha");
		String s4=new String("Nisha");
		
		System.out.println(s1==s3);
		System.out.println(s1==s4);
		
		System.out.println(s1.equals(s3));
		System.out.println(s3.equals(s4));
		
	}
}
