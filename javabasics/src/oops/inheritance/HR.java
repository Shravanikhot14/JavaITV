package oops.inheritance;

public class HR extends Employee{

	public HR(int id, String name, int salary) {
		super(id, name, salary);
	}

	void payroll()
	{
		System.out.println("HR payroll");
	}
	
	void pf()
	{
		System.out.println("HR PF");
	}
}
