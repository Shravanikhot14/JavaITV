package oops.inheritance;

public class Example2 {
	
	public static void main(String[] args) {
		
		Manager manager= new Manager(101, "John", 50000,10000);
		
		Employee employee=new Employee(102, "Alice", 40000);
		
		manager.assignnTask();
		
		HR hr=new HR(103,"Jay",70000);
		
		hr.payroll();
		hr.pf();
			
		
	}

}



