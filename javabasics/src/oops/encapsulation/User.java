package oops.encapsulation;

public class User {
	
	private int id;
	private String name;
	private int age;
	
	public void setId(int id)
	{
		if(id>99 && id<1000)
		{
			this.id=id;
			
		}
		else
		{
			System.out.println("Id should be 3 digit ");
		}
	}
	
	public int getId()
	{
		return id;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setAge(int age)
	{
		this.age=age;
	}
	
	public int getAge()
	{
		return age;
	}

}
