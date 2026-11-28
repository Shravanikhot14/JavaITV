package exceptionHandling;


import java.util.Scanner;

public class Example5 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a[]= {12,56,67,90};
		String name="Rohit";
		
		try {
			
			System.out.println("Enter the index of the array: ");
			int index = sc.nextInt();
			
			
			System.out.println("Value at index "+index+" is "+a[index]);
			
		}
		
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid index");
		}
		
		catch(NullPointerException e) {
			System.out.println("value is null");
		}
		finally {
			sc.close();
			System.out.println("Scanner closed");
		}
		
		
		System.out.println("Code----------------------------");
		
	}

}
