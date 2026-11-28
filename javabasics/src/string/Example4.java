package string;

public class Example4 {
	
	public static void main(String[] args) {
		
		String names[]= {"Nisha", "Riya", "Rohit", "Ramesh", "Amit","rina"};
		
		for(String s:names)
		{
			if(s.toUpperCase().startsWith("R"))
			{
				System.out.println(s);
			}
		}
	}

}
