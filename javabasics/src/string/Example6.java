package string;

public class Example6 {
	
	public static void main(String[] args) {
		
		String s="madam";
		int i=0;
		int j=s.length()-1;
		
		boolean isPalindrome=true;
		
		while(i<j)
		{
			if(s.charAt(i)!=s.charAt(j))
			{
				isPalindrome=false;
				break;
			}
			i++;
			j--;
		}
		
		if(isPalindrome)
		{
			System.out.println("String is a palindrome");
		}
		else
		{
			System.out.println("String is not a palindrome");
		}
		
	}

}
