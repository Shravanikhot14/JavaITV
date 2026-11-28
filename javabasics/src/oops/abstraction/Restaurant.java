package oops.abstraction;

public interface Restaurant {
	
	void menu();
	void order();
	void bill();
	
	default void method1()
	{
		
	}
	
	private void method2()
	{
		
	}
	
	static void method3()
	{
		
	}

}
