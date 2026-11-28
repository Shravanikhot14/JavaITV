package string;

public class Example11 {
	
	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("Hello");
		
		sb.insert(1, "ABC");
		System.out.println(sb);
		
		sb.delete(1,3);
		System.out.println(sb);
		
	}

}
