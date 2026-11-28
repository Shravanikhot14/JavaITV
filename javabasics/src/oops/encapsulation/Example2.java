package oops.encapsulation;

public class Example2 {
	
	public static void main(String[] args) {
		
		Student student=new Student(1,"Ram",21);
		student.setId(21);
		System.out.println(student.getId());
	}

}
