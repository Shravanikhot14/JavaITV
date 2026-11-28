package exceptionHandling;

public class Example2 {
	public static void main(String[] args) {
		
		System.out.println(5/2);
		System.out.println(15/2);
		
		try {
			System.out.println(5/0);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Cannot dive number by zero");
		}
		
		System.out.println(25/2);
		System.out.println(8/4);
		System.out.println("Code");
	}

}
