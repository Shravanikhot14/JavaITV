package string;

public class Example5 {
	
	public static void main(String[] args) {
		
		System.out.println("                Hello                    ".trim());
		String[] arr="I am learning Java".split(" ");
		System.out.println(arr.length);
		
		for(String word:arr)
		{
			System.out.println(word);
		}
		
	}

}
