package exceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example4 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int a[]= {12,56,67,90};
		
		try {
			
			System.out.println("Enter the index of the array: ");
			int index = sc.nextInt();
			
			
			System.out.println("Value at index "+index+" is "+a[index]);
			
		}
		
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid index");
		}
		
		catch(InputMismatchException e) {
			System.out.println("Invalid input");
		}
		
	}

}
