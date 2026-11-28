package exceptionHandling;

public class User {
	
	public void vote(int age)
	{
		if(age>=18)
		{
			System.out.println("You are eligible to vote");
		}
		else
		{
			throw new InvalidAgeException("Invalid age");
		}
	}
	
	
	public void search(String name) throws UserNotFoundException
	{
		if(name.equals("John"))
		{
			System.out.println("User is present");
		}
		else
		{
			throw new UserNotFoundException("User not found");
		}
	}

}
