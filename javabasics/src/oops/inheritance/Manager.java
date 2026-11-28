package oops.inheritance;

public class Manager extends Employee{
	
	int bonus;
	
	
	public Manager(int id, String name, int salary, int bonus) {
		super(id, name, salary);
		this.bonus = bonus;
	}
	
	void assignnTask()
	{
		System.out.println("Task assigned to employee");
	}
	void reviewTask()
	{
		System.out.println("Task reviewed by manager");
	}
	void approveTask()
	{
		System.out.println("Task approved my manager");
	}

}
