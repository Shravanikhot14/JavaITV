package oops.encapsulation;

public class Example1 {
	
	public static void main(String[] args) {
		
		User user=new User();
		user.setId(12345);
		System.out.println(user.getId());
		
		
		user.setName("Nisha");
		System.out.println(user.getName());
		
		user.setAge(21);;
		System.out.println(user.getAge());
		
	}

}
