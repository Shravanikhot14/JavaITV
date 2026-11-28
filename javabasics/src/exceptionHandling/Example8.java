package exceptionHandling;

public class Example8 {
	public static void main(String[] args) throws UserNotFoundException {
		User user=new User();
		user.vote(19);
		user.search("Nisha");
	}

}
