package oops;

public class Student {
	
	int id;
	String name;
	static String principal="ABC";
	
	public static String getPrincipal() {
		return principal;
	}
	public static void setPrincipal(String principal) {
		Student.principal = principal;
	}
	
	

}
