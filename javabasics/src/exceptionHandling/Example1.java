package exceptionHandling;

import java.util.Scanner;

public class Example1 {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		try
		{
			System.out.println("Enter number: ");
			int num1=sc.nextInt();
			System.out.println("Input is: "+num1);
		}
		
		catch(Exception e){
			System.out.println("wrong input");
		}
		
		
		
	}

}
