package exceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class FileHandling {
	
	public static void readFile() throws FileNotFoundException
	{
		new FileInputStream("abc.png");
		System.out.println("Data read from file: XYZ");
	}

}
