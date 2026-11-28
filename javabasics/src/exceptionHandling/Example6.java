package exceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Example6 {
	
	public static void main(String[] args) {
		
		try {
			FileInputStream fs=new FileInputStream("abc.png");
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
		}
	}

}
